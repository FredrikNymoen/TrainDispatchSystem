package edu.ntnu.stud.printer;

import edu.ntnu.stud.trainDeparture.TrainDeparture;

public class Printer {

  private String trainOutputPlacement="%-14s | %-4s | %-12s | %-12s | %-5s | %-8s";


  public void emptyPrint(){
    System.out.println();
  }

  public void printMenu(){
    System.out.println("Type 1: Show all the train departures");
    System.out.println("Type 2: Add a new train departure");
    System.out.println("Type 3: Set a new track to a train departure");
    System.out.println("Type 4: Delay a train departure");
    System.out.println("Type 5: Search for a train departure based on train number");
    System.out.println("Type 6: Search for a train departure based on destination");
    System.out.println("Type 7: Update the time");
    System.out.println("Type 8: Quit the application");
  }
  public void printWrongNumber(){
    System.out.println("####################");
    System.out.println("Choose a number between 1 and 8!");
  }

  public void printHeader(){
    System.out.println();
    System.out.println(String.format(trainOutputPlacement,
        "Departure time", "Line", "Train number", "Destination", "Track", "Delay"));
  }

  public void printPause(){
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

  public void printMessage(String message){
    System.out.println(message);
  }


}