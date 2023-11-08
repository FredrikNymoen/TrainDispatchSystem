package edu.ntnu.stud.userInputHandler;

import edu.ntnu.stud.station.Station;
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
    //int track = askForTrackNumber();

    station.setDeparture(trainNumber, destination, line, departureTime);
    showNewDeparture(trainNumber);
  }

  public int askForTrainNumber(boolean invalidIfNumberExist){
    while (true) {
      printer.printMessage("Write a train number");
      String trainNumber = inputReader.nextLine();
      String returnString = validator.readValidTrainNumber(trainNumber,station,invalidIfNumberExist);
      if (returnString.equals("valid")){
        return Integer.parseInt(trainNumber);
      }
      else {
        printer.printMessage(returnString);
      }
    }
  }

  public String askForDestination(){
    while (true) {
      printer.printMessage("Write a destination");
      String destination = inputReader.nextLine();
      String returnString = validator.readValidString(destination);
      if (returnString.equals("valid")){
        return destination;
      }
      else {
        printer.printMessage(returnString);
      }
    }
  }

  public String askForLine(){
    while (true) {
      printer.printMessage("Type a line for the train");
      String line = inputReader.nextLine();
      String returnString = validator.readValidString(line);
      if (returnString.equals("valid")){
        return line;
      }
      else {
        printer.printMessage(returnString);
      }
    }
  }

  public LocalTime askForTime(String typeOfTime){
    while (true) {
      printer.printMessage("What is the " + typeOfTime + "?");
      String time = inputReader.nextLine();
      String returnString = validator.readValidLocalTime(time);
      if (returnString.equals("valid")){
        return LocalTime.parse(time);
      }
      else {
        printer.printMessage(returnString);
      }
    }
  }

  public int askForTrackNumber(){
    while (true) {
      printer.printMessage("Type a track number");
      String track = inputReader.nextLine();
      String returnString = validator.readValidTrack(track);
      if (returnString.equals("valid")){
        return Integer.parseInt(track);
      }
      else {
        printer.printMessage(returnString);
      }
    }
  }


  public void showNewDeparture(int trainNumber){
    TrainDeparture trainDeparture = station.searchForTrainByNumber(trainNumber);
    header();
    printTrainDeparture(trainDeparture);
    pause();
  }

  public void getDepartures(){
    ArrayList<TrainDeparture> sortedDepartures = (ArrayList<TrainDeparture>) station.getSortedDepartures();
    header();
    sortedDepartures.forEach(this::printTrainDeparture);
    pause();
  }

  public void setTrack(){
    int trainNumber = askForTrainNumber(false);
    printer.printMessage("Type the new track number");
    int track = askForTrackNumber();
    station.setTrack(trainNumber,track);
  }

  public void setDelay(){
    printer.printMessage("Type the train number to the train you want to delay");
    int trainNumber = askForTrainNumber(false);
    LocalTime delay = askForTime("delay");
    station.setDelay(trainNumber,delay);
  }

  public void setTime(){
    printer.printMessage("Current time is " + station.getTime());
    LocalTime time = askForTime("new time");
    station.setTime(time);
    pause();
  }

  public void searchForTrainByNumber(){
    int trainNumber = askForTrainNumber(false);
    TrainDeparture traindeparture = station.searchForTrainByNumber(trainNumber);
    header();
    printTrainDeparture(traindeparture);
    pause();
  }

  public void searchForTrainByDestination(){
    String destination = askForDestination();
    ArrayList<TrainDeparture> destinationTrains=station.searchForTrainByDestination(destination);
    header();
    destinationTrains.forEach(this::printTrainDeparture);
    pause();
  }

  public void quit(){
    printer.printMessage("Goodbye!");
  }

}
