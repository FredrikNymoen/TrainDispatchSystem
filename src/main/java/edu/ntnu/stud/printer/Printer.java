package edu.ntnu.stud.printer;

import edu.ntnu.stud.utility.ColorPrint;
import edu.ntnu.stud.utility.ValidationResponses;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Printer {

  private final String trainOutputPlacement= "%-14s | %-4s | %-12s | %-12s | %-5s | %-8s";
  private final String trainOutputPlacementWhiteLines= "%-14s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-4s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-12s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-12s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-5s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-8s";

  public void emptyPrint(){
    System.out.println();
  }

  public void printMenu(){
    for(String option : Utility.OPTIONS){
      System.out.println(option);
    }
  }
  public void printWelcome(){
    printYellowText(ColorPrint.ANSI_BOLD + "Welcome to the Train Dispatch System!");
    System.out.println();
    printYellowText("This is a system for managing train departures at a station.");
    printYellowText("-----------------------------------------------");
  }
  public void printWrongNumber(){
    System.out.println();
    System.out.println("Choose a number between 1 and 8!");
    System.out.println();
  }

  public void printHeader(){
    System.out.println();
    printWhiteText(ColorPrint.ANSI_UNDERLINE + String.format(trainOutputPlacement,
        "Departure time", "Line", "Train number", "Destination", "Track", "Delay") + ColorPrint.ANSI_RESET);
  }

  public void printPause(){
    System.out.println();
    printWhiteText(ColorPrint.ANSI_BOLD + "Please wait...");
    System.out.println();
    try{
      Thread.sleep(2000);
    }
    catch (InterruptedException e){
      System.err.println("Thread interrupted");
    }
  }

  public void printTrainDeparture(TrainDeparture traindeparture){
    LocalTime delayedTime = traindeparture.getDepartureTime().plusHours(traindeparture.getDelay().getHour())
        .plusMinutes(traindeparture.getDelay().getMinute());
    System.out.println(String.format(trainOutputPlacementWhiteLines,
        (delayedTime.equals(traindeparture.getDepartureTime()) ? traindeparture.getDepartureTime()
            : ColorPrint.ANSI_STRIKETHROUGH + traindeparture.getDepartureTime() + ColorPrint.ANSI_RESET + "   " + ColorPrint.ANSI_YELLOW + delayedTime + ColorPrint.ANSI_RESET + " "),
        traindeparture.getLine(),
        traindeparture.getTrainNumber(),
        traindeparture.getDestination(),
        (traindeparture.getTrack() == -1 ? "-" : traindeparture.getTrack()),
        traindeparture.getDelay().equals(LocalTime.parse("00:00")) ? "" : traindeparture.getDelay()));
  }


  public void printErrorMessage(ValidationResponses validationResponses){
    System.out.println(ColorPrint.ANSI_RED + validationResponses.getValidationRespons() + ColorPrint.ANSI_RESET);
    System.out.println();
  }

  public void printYellowText(String text){
    System.out.println(ColorPrint.ANSI_YELLOW + text + ColorPrint.ANSI_RESET);
  }
  public void printWhiteText(String text){
    System.out.println(ColorPrint.ANSI_WHITE + text + ColorPrint.ANSI_RESET);
  }
  public void printWriteTrainNumber(){
    printWhiteText("Write a train number. (Number between 1 and 1000)");
  }
  public void printWriteDestination(){
    printWhiteText("Write a destination");
  }
  public void printWriteLine(){
    printWhiteText("Write a line for the train");
  }
  public void printWriteTime(String time){
    printWhiteText("What is the " + time + "? (On the format HH:MM)");
  }
  public void printSetTrack(){
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Set a track for the train (number over 0)" + ColorPrint.ANSI_RESET);
  }
  public void printWriteTrack(){
    printWhiteText("Write a track number. (Number over 0)");
  }
  public void printSetDelay(){
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Add a delay for the train. (On the format HH:MM)" + ColorPrint.ANSI_RESET);
  }
  public void printCurrentTime(LocalTime currentTime){
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Current time is " + currentTime + ColorPrint.ANSI_RESET);
  }
  public void printNoTrainsToDestination(String destination){
    System.out.println();
    printWhiteText("No trains to " + destination);
  }
  public void printGoodbye(){
    printWhiteText(ColorPrint.ANSI_BOLD + "Goodbye!" + ColorPrint.ANSI_RESET);
  }
  public void printBackToMenuQuestion(){
    printWhiteText("Do you want to go back to the menu? (y/n)");
  }


}