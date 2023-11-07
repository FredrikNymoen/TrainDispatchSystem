package edu.ntnu.stud.userInputHandler;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.inputValidator.InputValidator;
import edu.ntnu.stud.printer.Printer;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInputHandler {
  Scanner inputReader;
  Station station;
  InputValidator validator;
  Printer printer;

  public UserInputHandler()
  {
     inputReader = new Scanner(System.in);
     station = new Station();
     validator = new InputValidator();
     printer = new Printer();
  }
  String trainOutputPlacement="%-14s | %-4s | %-12s | %-12s | %-5s | %-8s";

  public void menu(){
    System.out.println("Type 1: Show all the train departures");
    System.out.println("Type 2: Add a new train departure");
    System.out.println("Type 3: Set a new track to a train departure");
    System.out.println("Type 4: Delay a train departure");
    System.out.println("Type 5: Search for a train departure based on train number");
    System.out.println("Type 6: Search for a train departure based on destination");
    System.out.println("Type 7: Update the time");
    System.out.println("Type 8: Quit the application");
  }

  public void wrongNumber(){
    System.out.println("####################");
    System.out.println("Choose a number between 1 and 8!");
  }

  public void header(){
    System.out.println();
    System.out.println(String.format(trainOutputPlacement,
        "Departure time", "Line", "Train number", "Destination", "Track", "Delay"));
  }

  public void pause(){
    System.out.println();
    System.out.println("Please wait...");
    System.out.println();
    try{
      Thread.sleep(2000);
    }
    catch (InterruptedException e){
      System.err.println("Thread interrupted");
    }
  }

  public void printTrainDeparture(TrainDeparture traindeparture){
    System.out.println(String.format(trainOutputPlacement,
        traindeparture.getDepartureTime(),
        traindeparture.getLine(),
        traindeparture.getTrainNumber(),
        traindeparture.getDestination(),
        traindeparture.getTrack(),
        traindeparture.getDelay()));
  }

  public void setDeparture(){
    System.out.println();

    int trainNumber = askForTrainNumber(true);
    String destination = askForDestination();
    String line = askForLine();
    LocalTime departureTime = askForTime("departure time");
    int track = askForTrackNumber();

    station.setDeparture(trainNumber, destination, line, departureTime, track);
    showNewDeparture(trainNumber);
  }

  public int askForTrainNumber(boolean invalidIfNumberExist){
    while (true) {
      System.out.println("Write a train number");
      String trainNumber = inputReader.nextLine();
      String returnString = validator.readValidTrainNumber(trainNumber,station,invalidIfNumberExist);
      if (returnString.equals("valid")){
        return Integer.parseInt(trainNumber);
      }
      else {
        System.out.println(returnString);
      }
    }
  }

  public String askForDestination(){
    while (true) {
      System.out.println("Write a destination");
      String destination = inputReader.nextLine();
      String returnString = validator.readValidString(destination);
      if (returnString.equals("valid")){
        return destination;
      }
      else {
        System.out.println(returnString);
      }
    }
  }

  public String askForLine(){
    while (true) {
      System.out.println("Type a line for the train");
      String line = inputReader.nextLine();
      String returnString = validator.readValidString(line);
      if (returnString.equals("valid")){
        return line;
      }
      else {
        System.out.println(returnString);
      }
    }
  }

  public LocalTime askForTime(String typeOfTime){
    while (true) {
      System.out.println("What is the " + typeOfTime + "?");
      String time = inputReader.nextLine();
      String returnString = validator.readValidLocalTime(time);
      if (returnString.equals("valid")){
        return LocalTime.parse(time);
      }
      else {
        System.out.println(returnString);
      }
    }
  }

  public int askForTrackNumber(){
    while (true) {
      System.out.println("Type a track number");
      String track = inputReader.nextLine();
      String returnString = validator.readValidTrack(track);
      if (returnString.equals("valid")){
        return Integer.parseInt(track);
      }
      else {
        System.out.println(returnString);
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
    System.out.println("Type the new track number");
    int track = askForTrackNumber();
    station.setTrack(trainNumber,track);
  }

  public void setDelay(){
    System.out.println("Type the train number to the train you want to delay");
    int trainNumber = askForTrainNumber(false);
    LocalTime delay = askForTime("delay");
    station.setDelay(trainNumber,delay);
  }

  public void setTime(){
    System.out.println("Current time is " + station.getTime());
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
    System.out.println("Goodbye!");
  }

}
