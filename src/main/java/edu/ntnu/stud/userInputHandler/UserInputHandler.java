package edu.ntnu.stud.userInputHandler;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.TrainDepartureInfo;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.inputValidator.InputValidator;
import edu.ntnu.stud.printer.Printer;
import java.time.LocalTime;
import java.util.ArrayList;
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
    while (true) {
      printer.printMessage("Write a train number");
      String trainNumber = inputReader.nextLine();
      String returnString = validator.readValidTrainNumber(trainNumber,station,invalidIfNumberExist);
      if (returnString.equals(Utility.VALID)){
        return Integer.parseInt(trainNumber);
      }
      else {
        printer.printErrorMessage(TrainDepartureInfo.TRAIN_NUMBER_NOT_NUMBER);
      }
    }
  }

  public String askForDestination(){
    while (true) {
      printer.printMessage("Write a destination");
      String destination = inputReader.nextLine();
      String returnString = validator.readValidString(destination);
      if (returnString.equals(Utility.VALID)){
        return destination.substring(0,1).toUpperCase()
            + destination.substring(1).toLowerCase();
      }
      else{
        printer.printErrorMessage(TrainDepartureInfo.DESTINATION);
      }
    }
  }

  public String askForLine(){
    while (true) {
      printer.printMessage("Type a line for the train");
      String line = inputReader.nextLine();
      String returnString = validator.readValidString(line);
      if (returnString.equals(Utility.VALID)){
        return line;
      }
      else {
        printer.printErrorMessage(TrainDepartureInfo.LINE);
      }
    }
  }

  public LocalTime askForTime(String typeOfTime){
    while (true) {
      printer.printMessage("What is the " + typeOfTime + "?");
      String time = inputReader.nextLine();
      String returnString = validator.readValidLocalTime(time);
      if (returnString.equals(Utility.VALID)){
        return LocalTime.parse(time);
      }
      else {
        printer.printErrorMessage(TrainDepartureInfo.TIME);
      }
    }
  }

  public int askForTrackNumber(){
    while (true) {
      printer.printMessage("Type a track number");
      String track = inputReader.nextLine();
      String returnString = validator.readValidTrack(track);
      if (returnString.equals(Utility.VALID)){
        return Integer.parseInt(track);
      }
      else {
        printer.printErrorMessage(TrainDepartureInfo.TRACK);
      }
    }
  }


  public void showDeparture(int trainNumber){
    header();
    printTrainDeparture(station.searchForTrainByNumber(trainNumber));
    pause();
  }

  public void getDepartures(){
    header();
    ((ArrayList<TrainDeparture>) station.getSortedDepartures()).forEach(this::printTrainDeparture);
    pause();
  }

  public void setTrack(){
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)){
      printer.printMessage("Type the new track number");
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
    printer.printMessage("Type the train number to the train you want to delay");
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)){
      LocalTime delay = askForTime("delay");
      station.setDelay(trainNumber,delay);
      showDeparture(trainNumber);
    }
    else {
      printer.printErrorMessage(TrainDepartureInfo.TRAIN_NUMBER_NOT_EXIST);
    }

  }

  public void setTime(){
    printer.printMessage("Current time is " + station.getTime());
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
    return station.getDepartures().containsKey(trainNumber);
  }

  public void searchForTrainByDestination(){
    String destination = askForDestination();
    ArrayList<TrainDeparture> destinationTrains=station.searchForTrainByDestination(destination);
    if(destinationTrains.isEmpty()){
      printer.printMessage("No trains to " + destination);
    }
    else{
      header();
      destinationTrains.forEach(this::printTrainDeparture);
      pause();
    }
  }

  public void quit(){
    printer.printMessage("Goodbye!");
  }
}
