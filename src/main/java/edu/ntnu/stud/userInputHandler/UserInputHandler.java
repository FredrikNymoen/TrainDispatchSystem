package edu.ntnu.stud.userInputHandler;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.TrainOptions;
import edu.ntnu.stud.utility.ValidationResponses;
import edu.ntnu.stud.utility.TypeOfTime;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.inputValidator.InputValidator;
import edu.ntnu.stud.printer.Printer;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.Scanner;

public class UserInputHandler {
  private final Scanner inputReader;
  private final InputValidator validator;
  private final Printer printer;
  private Station station;


  public UserInputHandler() {
    inputReader = new Scanner(System.in);
    station = new Station();
    validator = new InputValidator();
    printer = new Printer();
  }

  public void printWelcome(){
    printer.printWelcome();
  }

  public void menu(){
    printer.printMenu();
  }

  public void wrongNumber(){
    printer.printWrongNumber();
  }

  public void setDeparture(){
    printer.emptyPrint();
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
    printer.printPause();
  }

  public void getDepartures(boolean pause){
    printer.printHeader();
    station.getSortedDepartures().forEachRemaining(printer::printTrainDeparture);
    if(pause){
      printer.printPause();
    }
    else{
      printer.emptyPrint();
    }
  }

  public void setTrack(){
    printer.emptyPrint();
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)){
      printer.printSetTrack();
      int track = askForTrackNumber();
      station.setTrack(trainNumber,track);
      printer.printHeader();
      printer.printTrainDeparture(station.searchForTrainByNumber(trainNumber));
      printer.printPause();
    }
    else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SET_TRACK);
    }

  }


  public void askForNewSearch(TrainOptions trainOption){
    printer.printBackToMenuQuestion();
    String answer = inputReader.nextLine();
    if (answer.equals("n")){
      switch(trainOption){
        case SET_TRACK -> setTrack();
        case SET_DELAY -> setDelay();
        case SEARCH_FOR_TRAIN_BY_NUMBER -> searchForTrainByNumber();
        case SEARCH_FOR_TRAIN_BY_DESTINATION -> searchForTrainByDestination();
        default -> printer.printErrorMessage(ValidationResponses.WRONG_TIME_FORMAT);
      }
    }
    printer.emptyPrint();
  }

  public void setDelay(){
    getDepartures(false);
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

  public void setTime(){
    printer.emptyPrint();
    printer.printCurrentTime(station.getTime());
    LocalTime time = askForTime(TypeOfTime.NEW_TIME);
    station.setTime(time);
    printer.printPause();
  }

  public void searchForTrainByNumber(){
    printer.emptyPrint();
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
    printer.emptyPrint();
    String destination = askForDestination();
    Iterator<TrainDeparture> destinationTrains=station.searchForTrainByDestination(destination);
    if(destinationTrains.hasNext()){
      printer.printHeader();
      destinationTrains.forEachRemaining(printer::printTrainDeparture);
      printer.printPause();
    }
    else{
      printer.printNoTrainsToDestination(destination);
      askForNewSearch(TrainOptions.SEARCH_FOR_TRAIN_BY_DESTINATION);
    }
  }


  public void isEmptyDepartures(TrainOptions function) {
    if (station.getSortedDepartures().hasNext()) {
      switch (function) {
        case GET_DEPARTURES -> getDepartures(true); // "true" means "pause
        case SET_TRACK -> setTrack();
        case SET_DELAY -> setDelay();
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