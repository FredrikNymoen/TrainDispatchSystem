package edu.ntnu.stud.printer;

import edu.ntnu.stud.utility.ColorPrint;
import edu.ntnu.stud.utility.TrainDepartureInfo;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;

public class Printer {

  private String trainOutputPlacement="%-14s | %-4s | %-12s | %-12s | %-5s | %-8s";


  public void emptyPrint(){
    System.out.println();
  }

  public void printMenu(){
    for(String option : Utility.OPTIONS){
      printLightBlueText(option);
    }
    emptyPrint();
  }
  public void printWelcome(){
    printCyanBackgroundText(ColorPrint.ANSI_BOLD + "Welcome to the Train Dispatch System!");
    printLightBlueText("-----------------------------------------------");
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
        (traindeparture.getTrack() == -1 ? "-" : traindeparture.getTrack()),
        traindeparture.getDelay().equals(LocalTime.parse("00:00")) ? "" : traindeparture.getDelay()));
  }

  public void printMessage(String message){
    System.out.println(message);
  }

  public void printErrorMessage(TrainDepartureInfo trainDepartureInfo){
    switch (trainDepartureInfo){
      case TRAIN_NUMBER_NOT_NUMBER -> System.err.println("The train number has to be a number");
      case TRAIN_NUMBER_NOT_EXIST -> System.err.println("The train number does not exist");
      case TRAIN_NUMBER_ALREADY_EXIST -> System.err.println("The train number already exist");
      case DESTINATION -> System.err.println("The destination cannot be empty");
      case LINE -> System.err.println("The line cannot be empty");
      case TRACK -> System.err.println("The track has to be a number over 0");
      case TIME -> System.err.println("The time has to be in the format HH:MM");
    }

    emptyPrint();

  }

  public void printLightBlueText(String text){
    System.out.println(ColorPrint.ANSI_LIGHT_BLUE + text + ColorPrint.ANSI_RESET);
  }
  public void printCyanBackgroundText(String text){
    System.out.println(ColorPrint.ANSI_CYAN_BACKGROUND + text + ColorPrint.ANSI_RESET);
  }

}