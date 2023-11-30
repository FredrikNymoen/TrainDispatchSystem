package edu.ntnu.stud.utility;

/**
 * This class contains the options for the user on the main menu.
 */
public class MenuOptions {

  public static final String SHOW_DEPARTURES = "1"; //shows all the train departures
  public static final String SET_DEPARTURE = "2"; //sets a train departure
  public static final String SET_TRACK = "3"; //sets the track for a train departure
  public static final String SET_DELAY = "4"; //sets the delay for a train departure
  public static final String SEARCH_TRAIN_BY_NUMBER = "5"; //searches for a train departure by train number
  public static final String SEARCH_TRAIN_BY_DESTINATION = "6"; //searches for a train departure by destination
  public static final String UPDATE_TIME = "7"; //updates the time
  public static final String QUIT = "8"; //quits the application

  public static final String[] OPTIONS = {
      //the options for the user on the main menu as a String array
      ColorPrint.ANSI_WHITE + "[Type 1]:" + ColorPrint.ANSI_RESET + " Show train departures",
      ColorPrint.ANSI_WHITE + "[Type 2]:" + ColorPrint.ANSI_RESET + " Add train departure",
      ColorPrint.ANSI_WHITE + "[Type 3]:" + ColorPrint.ANSI_RESET
          + " Set Track for Train Departure",
      ColorPrint.ANSI_WHITE + "[Type 4]:" + ColorPrint.ANSI_RESET + " Delay Train Departure",
      ColorPrint.ANSI_WHITE + "[Type 5]:" + ColorPrint.ANSI_RESET + " Search by Train Number",
      ColorPrint.ANSI_WHITE + "[Type 6]:" + ColorPrint.ANSI_RESET + " Search by Destination",
      ColorPrint.ANSI_WHITE + "[Type 7]:" + ColorPrint.ANSI_RESET + " Update the time",
      ColorPrint.ANSI_WHITE + "[Type 8]:" + ColorPrint.ANSI_RESET + " Quit Application"};
}
