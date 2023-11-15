package edu.ntnu.stud.printer;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.ColorPrint;
import edu.ntnu.stud.utility.TrainDepartureInfo;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.awt.Color;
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
      case WRONG_TIME -> System.err.println("The time has to be in the format HH:MM");
      case WRONG_HOUR_OR_MINUTE -> System.err.println("The hour needs to be between 0 and 23 and the minutes needs to be between 0 and 59");
      case TIME_BEFORE_CURRENT_TIME -> System.err.println("The time cannot be before the current time");
      case DELAY_TOO_LONG -> System.err.println("Train delays must be scheduled before midnight");
    }

    emptyPrint();

  }


  public void printYellowText(String text){
    System.out.println(ColorPrint.ANSI_YELLOW + text);
  }
  public void printWhiteText(String text){
    System.out.println(ColorPrint.ANSI_WHITE + text + ColorPrint.ANSI_RESET);
  }



}