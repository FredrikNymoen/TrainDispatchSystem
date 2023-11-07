package edu.ntnu.stud.userInputHandler;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.userInputValidator.UserInputValidator;
import edu.ntnu.stud.visualization.Visualization;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class UserInputHandler {
  Scanner inputReader;
  Station station;
  UserInputValidator validator;
  Visualization visualization;

  public UserInputHandler()
  {
     inputReader = new Scanner(System.in);
     station = new Station();
     validator = new UserInputValidator();
     visualization = new Visualization();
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

    System.out.println("Write a train number");
    int trainNumber = validator.readValidTrainNumber("Write a train number",station);

    System.out.println("Write a destination");
    String destination = validator.readValidString("Write a destination");

    System.out.println("Type a line for the train");
    String line = validator.readValidString("Type a line for the train");

    System.out.println("What is the departure time?");
    LocalTime departureTime = LocalTime.parse(inputReader.nextLine());

    System.out.println("Type a track number");
    int track = validator.readValidTrack("Type a track number");


    station.setDeparture(trainNumber, destination, line, departureTime, track);
    showNewDeparture(trainNumber);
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
    System.out.println("Type the train number to the train you want to change the track to");
    int trainNumber = Integer.parseInt(inputReader.nextLine());
    System.out.println("Type the new track number");
    int track = Integer.parseInt(inputReader.nextLine());
    station.setTrack(trainNumber,track);
  }

  public void setDelay(){
    System.out.println("Type the train number to the train you want to delay");
    int trainNumber = Integer.parseInt(inputReader.nextLine());
    System.out.println("Type the new delay");
    LocalTime delay = LocalTime.parse(inputReader.nextLine());
    station.setDelay(trainNumber,delay);
  }

  public void setTime(){
    System.out.println("Current time is "+station.getTime());
    System.out.println("Type the new time");
    LocalTime time = LocalTime.parse(inputReader.nextLine());
    station.setTime(time);
    pause();
  }

  public void searchForTrainByNumber(){
    System.out.println("Type the train number");
    int trainNumber = Integer.parseInt(inputReader.nextLine());
    TrainDeparture traindeparture = station.searchForTrainByNumber(trainNumber);
    header();
    printTrainDeparture(traindeparture);
    pause();
  }

  public void searchForTrainByDestination(){
    System.out.println("Type the destination");
    String destination = inputReader.nextLine();
    ArrayList<TrainDeparture> destinationTrains=station.searchForTrainByDestination(destination);
    header();
    destinationTrains.forEach(this::printTrainDeparture);
    pause();
  }

  public void quit(){
    System.out.println("Goodbye!");
  }

  public void errorMessage(){
    System.err.println();
  }

}
