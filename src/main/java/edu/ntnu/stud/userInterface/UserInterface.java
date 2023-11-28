package edu.ntnu.stud.userInterface;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.TrainOptions;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.utility.ValidationResponses;
import edu.ntnu.stud.utility.TypeOfTime;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.inputValidator.InputValidator;
import edu.ntnu.stud.printer.Printer;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.Scanner;


public class UserInterface {
  private final Scanner inputReader;
  private final InputValidator validator;
  private final Printer printer;
  private Station station;
  private String choice="";


  public UserInterface() {
    inputReader = new Scanner(System.in);
    station = new Station();
    validator = new InputValidator();
    printer = new Printer();
  }

  public void printWelcome(){
    printer.printWelcome();
  }

  public void printMenu(){
    printer.printMenu(station.getTime());
  }

  public void wrongNumber(){
    printer.printWrongNumber();
  }

  public void menu() {
    while (!choice.equals(Utility.QUIT)){
      printMenu();
      choice=inputReader.nextLine();

      switch (choice){
        case Utility.SHOW_DEPARTURES ->
            isEmptyDepartures(TrainOptions.GET_DEPARTURES);
        case Utility.SET_DEPARTURE ->
            setDeparture();
        case Utility.SET_TRACK ->
            isEmptyDepartures(TrainOptions.SET_TRACK);
        case Utility.SET_DELAY ->
            isEmptyDepartures(TrainOptions.SET_DELAY);
        case Utility.SEARCH_TRAIN_BY_NUMBER ->
            isEmptyDepartures(TrainOptions.SEARCH_FOR_TRAIN_BY_NUMBER);
        case Utility.SEARCH_TRAIN_BY_DESTINATION ->
            isEmptyDepartures(TrainOptions.SEARCH_FOR_TRAIN_BY_DESTINATION);
        case Utility.SET_TIME ->
            updateTime();
        case Utility.QUIT ->
            quit();
        default ->
            wrongNumber();
      }
    }
  }

  public void setDeparture(){
    printer.printSeparator();
    int trainNumber = askForTrainNumber(true);
    station.setDeparture(trainNumber, askForDestination(), askForLine(), askForTime(TypeOfTime.DEPARTURE_TIME));
    showDeparture(trainNumber);
  }

  public int askForTrainNumber(boolean invalidIfNumberExist){
    boolean flag = false;
    String trainNumber = "";
    do {
      printer.printWriteTrainNumber();
      trainNumber = inputReader.nextLine();
      switch (validator.readValidTrainNumber(trainNumber,station,invalidIfNumberExist)) {
        case VALID -> flag = true;
        case TRAIN_NUMBER_EXIST -> printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_EXIST);
        case TRAIN_NUMBER_NOT_VALID_NUMBER -> printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_VALID_NUMBER);
      }
    } while (!flag);
    return Integer.parseInt(trainNumber);
  }

  public String askForDestination(){
    boolean flag = false;
    String destination = "";
    do {
      printer.printWriteDestination();
      destination = inputReader.nextLine();
      switch (validator.readValidDestination(destination)){
        case VALID -> flag = true;
        case EMPTY_DESTINATION -> printer.printErrorMessage(ValidationResponses.EMPTY_DESTINATION);
        case WRONG_DESTINATION -> printer.printErrorMessage(ValidationResponses.WRONG_DESTINATION);
      }
    } while (!flag);
    return destination.substring(0,1).toUpperCase()
        + destination.substring(1).toLowerCase();
  }

  public String askForLine(){
    boolean flag = false;
    String line = "";
    do {
      printer.printWriteLine();
      line = inputReader.nextLine();
      switch (validator.readValidLine(line)) {
        case VALID -> flag = true;
        case EMPTY_LINE -> printer.printErrorMessage(ValidationResponses.EMPTY_LINE);
        case TOO_MANY_CHARACTERS_IN_LINE -> printer.printErrorMessage(ValidationResponses.TOO_MANY_CHARACTERS_IN_LINE);
        case WRONG_LINE -> printer.printErrorMessage(ValidationResponses.WRONG_LINE);
      }
    } while (!flag);
    return line;
  }

  public LocalTime askForTime(TypeOfTime typeOfTime){
    boolean flag = false;
    String time = "";
    do {
      printer.printWriteTime(typeOfTime.getTypeOfTime());
      time = inputReader.nextLine();
      switch (validator.readValidLocalTime(time, station, typeOfTime)) {
        case VALID -> flag = true;
        case TIME_BEFORE_CURRENT_TIME -> printer.printErrorMessage(ValidationResponses.TIME_BEFORE_CURRENT_TIME);
        case WRONG_HOUR_OR_MINUTE -> printer.printErrorMessage(ValidationResponses.WRONG_HOUR_OR_MINUTE);
        case WRONG_TIME_FORMAT -> printer.printErrorMessage(ValidationResponses.WRONG_TIME_FORMAT);
      }
    } while (!flag);
    return LocalTime.parse(time);
  }

  public int askForTrackNumber(){
    boolean flag = false;
    String track = "";
    do {
      printer.printWriteTrack();
      track = inputReader.nextLine();
      switch (validator.readValidTrack(track)) {
        case VALID -> flag = true;
        case WRONG_TRACK_NUMBER -> printer.printErrorMessage(ValidationResponses.WRONG_TRACK_NUMBER);
      }
    } while (!flag);
    return Integer.parseInt(track);
  }


  public void showDeparture(int trainNumber){
    printer.printHeader();
    printer.printTrainDeparture(station.searchForTrainByNumber(trainNumber));
    printer.printSeparator();
  }

  public void getDepartures(){
    printer.printHeader();
    station.getSortedDepartures().forEachRemaining(printer::printTrainDeparture);
    printer.printSeparator();
  }

  public void setTrack(){
    printer.printSeparator();
    printer.printSetTrack();
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)){
      int track = askForTrackNumber();
      station.setTrack(trainNumber,track);
      printer.printHeader();
      printer.printTrainDeparture(station.searchForTrainByNumber(trainNumber));
      printer.printSeparator();
    }
    else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SET_TRACK);
    }

  }


  public void askForNewSearch(TrainOptions trainOption){
    boolean flag = false;
    do{
      printer.printBackToMenuQuestion();
      switch(inputReader.nextLine())
      {
        case Utility.YES -> flag = true;
        case Utility.NO -> {
          flag = true;
          isEmptyDepartures(trainOption);
        }
        default -> printer.printYesOrNo();
      }
    } while(!flag);
  }

  public void addDelay(){
    getDepartures();
    printer.printSetDelay();
    int trainNumber = askForTrainNumber(false);

    if (checkIfTrainNumberExist(trainNumber)) {
      LocalTime delay = askForTime(TypeOfTime.DELAY);
      switch (validator.readValidDelay(station.searchForTrainByNumber(trainNumber), delay)) {
        case VALID -> {
          station.setDelay(trainNumber, delay);
          showDeparture(trainNumber);
        }
        case DELAY_TOO_LONG -> {
          printer.printErrorMessage(ValidationResponses.DELAY_TOO_LONG);
          askForNewSearch(TrainOptions.SET_DELAY);
        }
      }
    } else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SET_DELAY);
    }

  }

  public void updateTime(){
    printer.printSeparator();
    printer.printCurrentTime(station.getTime());
    LocalTime time = askForTime(TypeOfTime.NEW_TIME);
    station.setTime(time);
    removePreviousDepartures();
    printer.printSeparator();
  }

  private void removePreviousDepartures() {
    Iterator<TrainDeparture> departures = station.getSortedDepartures();
    while (departures.hasNext()) {
      TrainDeparture currentDeparture = departures.next();
      if (currentDeparture.getLatestTime().isBefore(station.getTime())) {
        station.removeTrain(currentDeparture.getTrainNumber());
      }
    }
  }

  public void searchForTrainByNumber(){
    printer.printSeparator();
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)) {
      showDeparture(trainNumber);
    } else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SEARCH_FOR_TRAIN_BY_NUMBER);
    }
  }

  public boolean checkIfTrainNumberExist(int trainNumber){
    return station.checkIfTrainNumberExist(trainNumber);
  }

  public void searchForTrainByDestination(){
    printer.printSeparator();
    String destination = askForDestination();
    Iterator<TrainDeparture> destinationTrains=station.searchForTrainByDestination(destination);
    if(destinationTrains.hasNext()){
      printer.printHeader();
      destinationTrains.forEachRemaining(printer::printTrainDeparture);
      printer.printSeparator();
    }
    else{
      printer.printNoTrainsToDestination(destination);
      askForNewSearch(TrainOptions.SEARCH_FOR_TRAIN_BY_DESTINATION);
    }
  }


  public void isEmptyDepartures(TrainOptions function) {
    if (station.getSortedDepartures().hasNext()) {
      switch (function) {
        case GET_DEPARTURES -> getDepartures(); // "true" means "pause
        case SET_TRACK -> setTrack();
        case SET_DELAY -> addDelay();
        case SEARCH_FOR_TRAIN_BY_NUMBER -> searchForTrainByNumber();
        case SEARCH_FOR_TRAIN_BY_DESTINATION -> searchForTrainByDestination();
      }
    }
    else {
      printer.printErrorMessage(ValidationResponses.NO_TRAIN_DEPARTURES);
    }
  }

  public void makeInitialDepartures(){
    station.setDeparture(61,"Trondheim","RE30",LocalTime.parse("10:00"));
    station.setDeparture(65, "Oslo", "RE31", LocalTime.parse("11:30"));
    station.setDeparture(71, "Bergen", "L50", LocalTime.parse("13:45"));
    station.setDeparture(74, "Stavanger", "L32", LocalTime.parse("15:15"));
    station.setDeparture(78, "Drammen", "RE33", LocalTime.parse("17:30"));
  }

  public void quit(){
    printer.printGoodbye();
  }
}