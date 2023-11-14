package edu.ntnu.stud.utility;

public class Utility {
  public static final String SHOW_DEPARTURES = "1";
  public static final String SET_DEPARTURE = "2";
  public static final String SET_TRACK = "3";
  public static final String SET_DELAY = "4";
  public static final String SEARCH_TRAIN_BY_NUMBER = "5";
  public static final String SEARCH_TRAIN_BY_DESTINATION = "6";
  public static final String SET_TIME = "7";
  public static final String QUIT = "8";

  public static final String VALID = "valid";
  public static final String INVALID = "INVALID";
  public static final String TRAIN_NUMBER_EXISTS = "Train number exists";

  public static final String[] OPTIONS = {
      "Type 1: Show all the train departures",
      "Type 2: Add a new train departure",
      "Type 3: Set a new track to a train departure",
      "Type 4: Delay a train departure",
      "Type 5: Search for a train departure based on train number",
      "Type 6: Search for a train departure based on destination",
      "Type 7: Update the time",
      "Type 8: Quit the application"};
  }
