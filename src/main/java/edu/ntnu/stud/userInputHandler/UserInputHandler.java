package edu.ntnu.stud.userInputHandler;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.ColorPrint;
import edu.ntnu.stud.utility.TrainDepartureInfo;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.inputValidator.InputValidator;
import edu.ntnu.stud.printer.Printer;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class UserInputHandler {
  private Scanner inputReader;
  private Station station;
  private InputValidator validator;
  private Printer printer;

  public UserInputHandler()
  {
    inputReader = new Scanner(System.in);
    station = new Station();
    validator = new InputValidator();
    printer = new Printer();
    printer.printWelcome();
  }

  public void menu(){
    printer.printMenu();
  }

  public void wrongNumber(){
    printer.printWrongNumber();
  }

  public void header(){
    printer.printHeader();
  }

  public void pause(){
    printer.printPause();
  }

  public void printTrainDeparture(TrainDeparture traindeparture){
    printer.printTrainDeparture(traindeparture);
  }

  public void setDeparture(){
    printer.emptyPrint();

    int trainNumber = askForTrainNumber(true);
    String destination = askForDestination();
    String line = askForLine();
    LocalTime departureTime = askForTime("departure time");

    station.setDeparture(trainNumber, destination, line, departureTime);
    showDeparture(trainNumber);
  }


  public int askForTrainNumber(boolean invalidIfNumberExist){
    boolean flag = false;
    String trainNumber = "";
    do {
      printer.printWhiteText("Write a train number");
      trainNumber = inputReader.nextLine();
      String returnString = validator.readValidTrainNumber(trainNumber,station,invalidIfNumberExist);
      if (returnString.equals(Utility.VALID)){
        flag = true;
      } else if (returnString.equals(Utility.TRAIN_NUMBER_EXISTS)) {
        printer.printErrorMessage(TrainDepartureInfo.TRAIN_NUMBER_ALREADY_EXIST);
      } else {
        printer.printErrorMessage(TrainDepartureInfo.TRAIN_NUMBER_NOT_NUMBER);
      }
    }while (!flag);
    return Integer.parseInt(trainNumber);
  }

  public String askForDestination(){
    boolean flag = false;
    String destination = "";
    do {
      printer.printWhiteText("Write a destination");
      destination = inputReader.nextLine();
      String returnString = validator.readValidString(destination);
      if (returnString.equals(Utility.VALID)){
        flag=true;
      }
      else{
        printer.printErrorMessage(TrainDepartureInfo.DESTINATION);
      }
    } while (!flag);
    return destination.substring(0,1).toUpperCase()
        + destination.substring(1).toLowerCase();
  }

  public String askForLine(){
    boolean flag = false;
    String line = "";
    do {
      printer.printWhiteText("Type a line for the train");
      line = inputReader.nextLine();
      String returnString = validator.readValidString(line);
      if (returnString.equals(Utility.VALID)){
        flag=true;
      }
      else {
        printer.printErrorMessage(TrainDepartureInfo.LINE);
      }
    } while (!flag);
    return line;
  }

  public LocalTime askForTime(String typeOfTime){
    boolean flag = false;
    String time = "";
    do {
      printer.printWhiteText("What is the " + typeOfTime + "?");
      time = inputReader.nextLine();
      String returnString = validator.readValidLocalTime(time,station,typeOfTime);
      if (returnString.equals(Utility.VALID)){
        flag=true;
      }
      else if (returnString.equals(Utility.TIME_BEFORE_CURRENT_TIME)){
        printer.printErrorMessage(TrainDepartureInfo.TIME_BEFORE_CURRENT_TIME);
      }
      else if (returnString.equals(Utility.WRONG_HOUR_OR_MINUTE)){
        printer.printErrorMessage(TrainDepartureInfo.WRONG_HOUR_OR_MINUTE);
      }
      else {
        printer.printErrorMessage(TrainDepartureInfo.WRONG_TIME);
      }
    } while (!flag);
    return LocalTime.parse(time);
  }

  public int askForTrackNumber(){
    boolean flag = false;
    String track = "";
    do {
      printer.printWhiteText("Type a track number");
      track = inputReader.nextLine();
      String returnString = validator.readValidTrack(track);
      if (returnString.equals(Utility.VALID)){
        flag=true;
      }
      else {
        printer.printErrorMessage(TrainDepartureInfo.TRACK);
      }
    } while (!flag);
    return Integer.parseInt(track);
  }


  public void showDeparture(int trainNumber){
    header();
    printTrainDeparture(station.searchForTrainByNumber(trainNumber));
    pause();
  }

  public void getDepartures(boolean pause){
    header();
    station.getSortedDepartures().forEachRemaining(this::printTrainDeparture);
    if(pause){
      pause();
    }
    else{
      printer.emptyPrint();
    }
  }

  public void setTrack(){
    getDepartures(false);
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)){
      printer.printWhiteText(ColorPrint.ANSI_UNDERLINE + "Type the new track number");
      int track = askForTrackNumber();
      station.setTrack(trainNumber,track);
      header();
      printTrainDeparture(station.searchForTrainByNumber(trainNumber));
      pause();
    }
    else {
      printer.printErrorMessage(TrainDepartureInfo.TRAIN_NUMBER_NOT_EXIST);
    }

  }

  public void setDelay(){
    boolean flag = false;
    getDepartures(false);
    printer.printWhiteText(ColorPrint.ANSI_UNDERLINE + "Type the train number to the train you want to delay" + ColorPrint.ANSI_RESET);
    int trainNumber = askForTrainNumber(false);
    do {
      if (checkIfTrainNumberExist(trainNumber)) {
        LocalTime delay = askForTime("delay");
        String response = validator.readValidDelay(station.searchForTrainByNumber(trainNumber),
            delay);
        if (response.equals(Utility.VALID)) {
          station.setDelay(trainNumber, delay);
          showDeparture(trainNumber);
          flag = true;
        } else {
          printer.printErrorMessage(TrainDepartureInfo.DELAY_TOO_LONG);
        }
      }
    } while(!flag);

  }

  public void setTime(){
    printer.printWhiteText(ColorPrint.ANSI_UNDERLINE + "Current time is " + station.getTime() + ColorPrint.ANSI_RESET);
    LocalTime time = askForTime("new time");
    station.setTime(time);
    pause();
  }

  public void searchForTrainByNumber(){
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)){
      showDeparture(trainNumber);
    }
    else {
      printer.printErrorMessage(TrainDepartureInfo.TRAIN_NUMBER_NOT_EXIST);
    }
  }

  public boolean checkIfTrainNumberExist(int trainNumber){
    return station.checkIfTrainNumberExist(trainNumber);
  }

  public void searchForTrainByDestination(){
    String destination = askForDestination();
    Iterator<TrainDeparture> destinationTrains=station.searchForTrainByDestination(destination);
    if(!destinationTrains.hasNext()){
      printer.printWhiteText("No trains to " + destination);
    }
    else{
      header();
      destinationTrains.forEachRemaining(this::printTrainDeparture);
      pause();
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
    printer.printWhiteText("Goodbye!");
  }
}
