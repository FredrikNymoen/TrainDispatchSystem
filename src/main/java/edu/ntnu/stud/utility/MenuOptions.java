package edu.ntnu.stud.utility;

/**
 * This class contains the options for the user on the main menu.
 */
public class MenuOptions {

  /**
   * This class is not meant to be instantiated.
   */
  private MenuOptions() {
  }

  public static final String SHOW_DEPARTURES = "1"; //shows all the train departures
  public static final String SET_DEPARTURE = "2"; //sets a train departure
  public static final String SET_TRACK = "3"; //sets the track for a train departure
  public static final String SET_DELAY = "4"; //sets the delay for a train departure
  public static final String SEARCH_TRAIN_BY_NUMBER = "5"; //searches for train by train number
  public static final String SEARCH_TRAIN_BY_DESTINATION = "6"; //searches for trains by destination
  public static final String UPDATE_TIME = "7"; //updates the time
  public static final String QUIT = "8"; //quits the application
}
