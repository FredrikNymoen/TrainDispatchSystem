package edu.ntnu.stud.visualization;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Visualization {
  Scanner inputReader = new Scanner(System.in);
  Station station = new Station();

  public void menu(){
    System.out.println();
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

  public void setDeparture(){
    System.out.println();
    System.out.println("Write a train number");
    int trainNumber = inputReader.nextInt();
    inputReader.nextLine();
    System.out.println("Write a destination");
    String destination = inputReader.nextLine();
    System.out.println("Type a line for the train");
    String line = inputReader.nextLine();
    System.out.println("What is the departure time?");
    LocalTime departureTime = LocalTime.parse(inputReader.nextLine());
    System.out.println("Type a track number");
    int track = inputReader.nextInt();

    station.setDeparture(trainNumber, destination, line, departureTime, track);
  }

  public void getDepartures(){
    ArrayList<TrainDeparture>sortedDepartures =station.getDepartures();
    for (TrainDeparture trainDeparture : sortedDepartures) {
      System.out.println(trainDeparture.getTrainNumber());
      System.out.println(trainDeparture.getDestination());
      System.out.println(trainDeparture.getLine());
      System.out.println(trainDeparture.getDepartureTime());
      System.out.println(trainDeparture.getTrack());
      System.out.println(trainDeparture.getDelay());
      System.out.println("####################");
    }
  }

  public void quit(){
    System.out.println("Goodbye!");
  }


}
