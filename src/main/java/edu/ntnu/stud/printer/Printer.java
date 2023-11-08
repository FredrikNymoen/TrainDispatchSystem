package edu.ntnu.stud.printer;

import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;

public class Printer {

  private String trainOutputPlacement="%-14s | %-4s | %-12s | %-12s | %-5s | %-8s";


  public void emptyPrint(){
    System.out.println();
  }

  public void printMenu(){
    for(String option : Utility.OPTIONS){
      System.out.println(option);
    }
    emptyPrint();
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
    emptyPrint();
    System.out.println("Please wait...");
    emptyPrint();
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

  public void printErrorMessage(String string){
    if(string.equals("train number")) {
      System.err.println("The train number has to be a number");
    }
    else if (string.equals("destination")){
      System.err.println("The destination cannot be empty");
    }
    else if (string.equals("line")){
      System.err.println("The line cannot be empty");
    }
    else if (string.equals("track")){
      System.err.println("The track has to be a number");
    }
    else if (string.equals("time")){
      System.err.println("The time has to be in the format HH:MM");
    }

  }


}