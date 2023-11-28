package edu.ntnu.stud.printer;

import edu.ntnu.stud.utility.ColorPrint;
import edu.ntnu.stud.utility.ValidationResponses;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.awt.Color;
import java.time.LocalTime;
import java.util.concurrent.CompletableFuture;

public class Printer {

  private final String trainOutputPlacement= "%-14s | %-4s | %-12s | %-12s | %-5s | %-8s";
  private final String trainOutputPlacementWhiteLines= "%-14s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-4s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-12s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-12s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-5s" + ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET + "%-8s";


  public void emptyPrint(){
    System.out.println();
  }

  public void printSeparator(){
    System.out.println();
    System.out.println("----------------------------------------------------------------------");
    System.out.println();
  }

  public void printMenu(LocalTime currentTime){
    System.out.println("Current time: " + ColorPrint.ANSI_WHITE + ColorPrint.ANSI_BLACK_BACKGROUND + currentTime + ColorPrint.ANSI_RESET);
    for(String option : Utility.OPTIONS){
      System.out.println(option);
    }
    printArrow();
  }

  public void printArrow(){
    System.out.print("➜: ");
  }

  public void printWelcome(){
    printYellowText(ColorPrint.ANSI_BOLD + "Welcome to the Train Dispatch System!");
    System.out.println();
    printYellowText("This is a system for managing train departures at a station.");
    printYellowText("-----------------------------------------------");
  }
  public void printWrongNumber(){
    System.out.println();
    System.out.println(ColorPrint.ANSI_RED + "Choose a number between 1 and 8!" + ColorPrint.ANSI_RESET);
    System.out.println();
  }

  public void printHeader(){
    System.out.println();
    printWhiteText(ColorPrint.ANSI_UNDERLINE + String.format(trainOutputPlacement,
        "Departure time", "Line", "Train number", "Destination", "Track", "Delay") + ColorPrint.ANSI_RESET);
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
    printArrow();
  }
  public void printWriteDestination(){
    printWhiteText("Write a destination");
    printArrow();
  }
  public void printWriteLine(){
    printWhiteText("Write a line for the train");
    printArrow();
  }
  public void printWriteTime(String time){
    printWhiteText("What is the " + time + "? (On the format HH:MM)");
    printArrow();
  }
  public void printSetTrack(){
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Set a track for the train" + ColorPrint.ANSI_RESET);
  }
  public void printWriteTrack(){
    printWhiteText("Write a track number. (Number over 0)");
    printArrow();
  }
  public void printSetDelay(){
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Add a delay for the train" + ColorPrint.ANSI_RESET);
  }
  public void printCurrentTime(LocalTime currentTime){
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Current time is " + ColorPrint.ANSI_BLACK_BACKGROUND + currentTime + ColorPrint.ANSI_RESET);
  }
  public void printNoTrainsToDestination(String destination){
    System.out.println();
    printWhiteText(ColorPrint.ANSI_BOLD + "No trains to " + destination + ColorPrint.ANSI_RESET);
  }
  public void printGoodbye(){
    printWhiteText(ColorPrint.ANSI_BOLD + "Goodbye!" + ColorPrint.ANSI_RESET);
  }
  public void printBackToMenuQuestion(){
    printWhiteText("Do you want to go back to the menu? (y/n)");
    printArrow();
  }

  public void printYesOrNo() {
    System.out.println(ColorPrint.ANSI_RED + "Please answer with 'y' or 'n'" + ColorPrint.ANSI_RESET);
  }
}