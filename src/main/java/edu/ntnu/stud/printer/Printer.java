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
      printMessage(option);
    }
    emptyPrint();
  }
  public void printWelcome(){
    printYellowText(ColorPrint.ANSI_BOLD + "Welcome to the Train Dispatch System!");
    emptyPrint();
    printYellowText("This is a system for managing train departures at a station.");
    printYellowText("-----------------------------------------------");
  }
  public void printWrongNumber(){
    emptyPrint();
    System.out.println("Choose a number between 1 and 8!");
    emptyPrint();
  }

  public void printHeader(){
    System.out.println();
    printWhiteText(ColorPrint.ANSI_UNDERLINE + String.format(trainOutputPlacement,
        "Departure time", "Line", "Train number", "Destination", "Track", "Delay") + ColorPrint.ANSI_RESET);
  }

  public void printPause(){
    emptyPrint();
    printWhiteText(ColorPrint.ANSI_BOLD + "Please wait...");
    emptyPrint();
    try{
      Thread.sleep(2000);
    }
    catch (InterruptedException e){
      System.err.println("Thread interrupted");
    }
  }

  public void printTrainDeparture(TrainDeparture traindeparture){
    printMessage(String.format(trainOutputPlacementWhiteLines,
        formatTime(traindeparture,"originalTime") + "   " + formatTime(traindeparture,"delayedTime") + " ",
        traindeparture.getLine(),
        traindeparture.getTrainNumber(),
        traindeparture.getDestination(),
        (traindeparture.getTrack() == -1 ? "-" : traindeparture.getTrack()),
        traindeparture.getDelay().equals(LocalTime.parse("00:00")) ? "" : traindeparture.getDelay()));
  }
  private String formatTime(TrainDeparture trainDeparture,String type) {
    String response="";
    if (type.equals("originalTime")) {
      if(trainDeparture.getDelay().equals(LocalTime.parse("00:00"))){
        response = trainDeparture.getDepartureTime().format(DateTimeFormatter.ofPattern("HH:mm"));
      }
      else{
        response = ColorPrint.ANSI_STRIKETHROUGH + trainDeparture.getDepartureTime().format(DateTimeFormatter.ofPattern("HH:mm")) + ColorPrint.ANSI_RESET;
      }

    } else {
      if (!trainDeparture.getDelay().equals(LocalTime.parse("00:00"))) {
        response = ColorPrint.ANSI_YELLOW + trainDeparture.getNewDepartureTime().format(DateTimeFormatter.ofPattern("HH:mm")) + ColorPrint.ANSI_RESET;
      }
    }
    return response;
  }



  public void printErrorMessage(ValidationResponses validationResponses){
    System.out.println(ColorPrint.ANSI_RED + validationResponses.getValidationRespons() + ColorPrint.ANSI_RESET);
    emptyPrint();
  }

  public void printMessage(String message){
    System.out.println(message);
  }
  public void printYellowText(String text){
    System.out.println(ColorPrint.ANSI_YELLOW + text);
  }
  public void printWhiteText(String text){
    System.out.println(ColorPrint.ANSI_WHITE + text + ColorPrint.ANSI_RESET);
  }



}