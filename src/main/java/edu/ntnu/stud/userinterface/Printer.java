package edu.ntnu.stud.userinterface;

import edu.ntnu.stud.traindeparture.TrainDeparture;
import edu.ntnu.stud.utility.ColorPrint;
import edu.ntnu.stud.utility.MenuOptions;
import edu.ntnu.stud.utility.ValidationResponses;
import java.time.LocalTime;

/**
 * Printer class is responsible for printing information to the user.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 */
public class Printer {

  private final String[] tablePlacement = {
      "%-14s",
      "%-4s",
      "%-12s",
      "%-16s",
      "%-5s",
      "%-8s"
  };
  private final String trainOutputPlacement =
      String.join(" | ", tablePlacement); //the placement for the train departure information
  private final String trainOutputPlacementWhiteLines =
      String.join(ColorPrint.ANSI_WHITE + " | " + ColorPrint.ANSI_RESET, tablePlacement);

  private final String[] menuOptionsName = { //the menu options
      "Show train departures",
      "Add train departure",
      "Set Track for Train Departure",
      "Delay Train Departure",
      "Search by Train Number",
      "Search by Destination",
      "Update the time",
      "Quit Application"
  };

  /**
   * Prints an arrow for the user to know where to write.
   */
  public void printArrow() {
    System.out.print("➜: ");
  }

  /**
   * Prints a separator.
   */
  public void printSeparator() {
    System.out.println();
    System.out.println(
        "--------------------------------------------------------------------------");
    System.out.println();
  }

  /**
   * Prints a small separator.
   */
  public void printSmallSeparator() {
    System.out.println();
    System.out.println(
        "--------------------------------------------------------------------------");
  }

  /**
   * Prints the menu with the variable "options".
   *
   * @param currentTime the current time
   */
  public void printMenu(LocalTime currentTime) {
    printCurrentTime(currentTime);
    for (int i = 0; i < menuOptionsName.length; i++) {
      MenuOptions action = MenuOptions.values()[i];
      System.out.println(
          ColorPrint.ANSI_WHITE + "[Type " + action.getNumber() + "]:" + ColorPrint.ANSI_RESET + " "
              + menuOptionsName[i]);
    }
    printArrow();
  }

  /**
   * Prints the current time.
   *
   * @param currentTime the current time
   */
  public void printCurrentTime(LocalTime currentTime) {
    System.out.println(
        "Current time: " + ColorPrint.ANSI_WHITE + ColorPrint.ANSI_BLACK_BACKGROUND + currentTime
            + ColorPrint.ANSI_RESET);
  }

  /**
   * Prints the welcome message at the start of the program.
   */
  public void printWelcome() {
    printYellowText(ColorPrint.ANSI_BOLD + "Welcome to the Train Dispatch System!");
    System.out.println();
    printYellowText("This is a system for managing train departures at a station.");
    printYellowText("-----------------------------------------------");
  }

  /**
   * Prints an error message that the user must choose a number between 1 and 8 when the user is on
   * the menu.
   */
  public void printWrongNumber() {
    System.out.println();
    System.out.println(
        ColorPrint.ANSI_RED + "Choose a number between 1 and 8!" + ColorPrint.ANSI_RESET);
    System.out.println();
  }

  /**
   * Prints the header for the train departures table that shows the train departures.
   */
  public void printHeader() {
    System.out.println();
    printWhiteText(ColorPrint.ANSI_UNDERLINE + String.format(trainOutputPlacement,
        //the placement for the train departure information
        "Departure time", "Line", "Train number", "Destination", "Track", "Delay")
        + ColorPrint.ANSI_RESET);
  }

  /**
   * Prints a train departure. It prints the departure time, line, train number, destination, track
   * and delay. If the train is delayed, the original departure time gets a strikethrough and the
   * delayed time show up next to it in yellow. If the train has no track, there will be a dash
   * instead of a number. If the train is not delayed, the delay will be empty.
   *
   * @param trainDeparture the train departure to be printed
   */
  public void printTrainDeparture(TrainDeparture trainDeparture) {
    System.out.printf(trainOutputPlacementWhiteLines,
        //the placement for the train departure information with white lines
        (trainDeparture.getLatestTime().equals(trainDeparture.getDepartureTime())
            ? trainDeparture.getDepartureTime()
            : ColorPrint.ANSI_STRIKETHROUGH + trainDeparture.getDepartureTime()
                + ColorPrint.ANSI_RESET + "   " + ColorPrint.ANSI_YELLOW
                + trainDeparture.getLatestTime()
                + ColorPrint.ANSI_RESET + " "),
        //if delayed, original departure has strikethrough, delayed time in yellow.
        trainDeparture.getLine(),
        trainDeparture.getTrainNumber(),
        trainDeparture.getDestination(),
        (trainDeparture.getTrack() == -1 ? "-" : trainDeparture.getTrack()),
        //if the train has no track, there will be a dash instead of a number.
        trainDeparture.getDelay().equals(LocalTime.parse("00:00")) ? ""
            : trainDeparture.getDelay()); //if the train is not delayed, the delay will be empty.
    System.out.println(); //new line
  }

  /**
   * Prints a message in red based on the ValidationResponses enum.
   *
   * @param validationResponses the ValidationResponses enum
   */
  public void printErrorMessage(ValidationResponses validationResponses) {
    System.out.println(
        ColorPrint.ANSI_RED + validationResponses.getValidationResponse() + ColorPrint.ANSI_RESET);
    System.out.println();
  }

  /**
   * prints a message in yellow.
   *
   * @param text the text to be printed in yellow
   */
  public void printYellowText(String text) {
    System.out.println(ColorPrint.ANSI_YELLOW + text + ColorPrint.ANSI_RESET);
  }

  /**
   * prints a message in white.
   *
   * @param text the text to be printed in white
   */
  public void printWhiteText(String text) {
    System.out.println(ColorPrint.ANSI_WHITE + text + ColorPrint.ANSI_RESET);
  }

  /**
   * asks the user to write a train number.
   */
  public void printWriteTrainNumber() {
    printWhiteText("Write a train number. (Number between 1 and 1000)");
    printArrow();
  }

  /**
   * asks the user to write a destination.
   */
  public void printWriteDestination() {
    printWhiteText("Write a destination (only letters)");
    printArrow();
  }

  /**
   * asks the user to write a line.
   */
  public void printWriteLine() {
    printWhiteText("Write a line for the train (max 4 characters)");
    printArrow();
  }

  /**
   * asks the user to write a time (departure time, new time or delay).
   *
   * @param time the type of time the user wants to set (departure time, new time or delay)
   */
  public void printWriteTime(String time) {
    printWhiteText("What is the " + time + "? (On the format HH:MM)");
    printArrow();
  }

  /**
   * asks the user to write a track number.
   */
  public void printWriteTrack() {
    printWhiteText("Write a track number. (Number between 1 and 100)");
    printArrow();
  }

  /**
   * The headline for the menu option "Set Track for Train Departure".
   */
  public void printSetTrack() {
    System.out.println();
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Set a track for the train" + ColorPrint.ANSI_RESET);
  }

  /**
   * The headline for the menu option "Delay Train Departure".
   */
  public void printSetDelay() {
    System.out.println();
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Add a delay for the train" + ColorPrint.ANSI_RESET);
  }

  /**
   * The headline for the menu option "Search by train number".
   */
  public void printSearchForTrainByNumber() {
    System.out.println();
    printWhiteText(
        ColorPrint.ANSI_UNDERLINE + "Search for train by train number" + ColorPrint.ANSI_RESET);
  }

  /**
   * The headline for the menu option "Search by destination".
   */
  public void printSearchForTrainByDestination() {
    System.out.println();
    printWhiteText(
        ColorPrint.ANSI_UNDERLINE + "Search for train by destination" + ColorPrint.ANSI_RESET);
  }

  /**
   * The headline for the menu option "Update the time".
   */
  public void printUpdateTheTime(LocalTime currentTime) {
    printWhiteText(ColorPrint.ANSI_UNDERLINE + "Update the time" + ColorPrint.ANSI_RESET);
    printCurrentTime(currentTime);
    System.out.println("Notice: To not update the time, just write the current time");
  }

  /**
   * Informs the user that there are noe trains departing to the destination the user searched for.
   *
   * @param destination the destination the user searched for
   */
  public void printNoTrainsToDestination(String destination) {
    System.out.println();
    printWhiteText(ColorPrint.ANSI_BOLD + "No trains to " + destination + ColorPrint.ANSI_RESET);
    System.out.println();
  }

  /**
   * Prints a goodbye message when the user quits the program.
   */
  public void printGoodbye() {
    System.out.println();
    printWhiteText(ColorPrint.ANSI_BOLD + "Goodbye!" + ColorPrint.ANSI_RESET);
  }

  /**
   * Asks the user if the user wants to go back to the menu. They can answer with 'y' or 'n'.
   */
  public void printBackToMenuQuestion() {
    printWhiteText("Do you want to go back to the menu? (y/n)");
    printArrow();
  }

  /**
   * Prints a message in red that the user must answer with 'y' or 'n'.
   */
  public void printYesOrNo() {
    System.out.println(
        ColorPrint.ANSI_RED + "Please answer with 'y' or 'n'" + ColorPrint.ANSI_RESET);
  }

  /**
   * Prints in yellow that the train has already departed.
   *
   * @param trainDeparture the train departure that has already departed
   */
  public void trainHasDeparted(TrainDeparture trainDeparture) {
    System.out.println();
    printYellowText(
        ColorPrint.ANSI_BOLD + "The " + trainDeparture.getLine() + " train with train number "
            + trainDeparture.getTrainNumber() + " has already departed to "
            + trainDeparture.getDestination() + " " + trainDeparture.getLatestTime()
            + ColorPrint.ANSI_RESET);
  }

  /**
   * Prints the new time when the user updates the time.
   *
   * @param newTime the new time
   */
  public void printNewTime(LocalTime newTime) {
    System.out.println();
    printWhiteText(ColorPrint.ANSI_BOLD + "The new time is: " + newTime + ColorPrint.ANSI_RESET);
  }
}
