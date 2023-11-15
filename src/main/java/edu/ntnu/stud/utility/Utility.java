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
  public static final String WRONG_HOUR_OR_MINUTE = "The hour needs to be between 0 and 23 and the minutes needs to be between 0 and 59";
  public static final String TIME_BEFORE_CURRENT_TIME = "The time cannot be before the current time";
  public static final String TRAIN_NUMBER_EXISTS = "Train number exists";

  public static final String[] OPTIONS = {
      ColorPrint.ANSI_WHITE + "[Type 1]:" + ColorPrint.ANSI_RESET + " Show train departures",
      ColorPrint.ANSI_WHITE + "[Type 2]:" + ColorPrint.ANSI_RESET + " Add train departure",
      ColorPrint.ANSI_WHITE + "[Type 3]:" + ColorPrint.ANSI_RESET + " Set Track for Train Departure",
      ColorPrint.ANSI_WHITE + "[Type 4]:" + ColorPrint.ANSI_RESET + " Delay Train Departure",
      ColorPrint.ANSI_WHITE + "[Type 5]:" + ColorPrint.ANSI_RESET + " Search by Train Number",
      ColorPrint.ANSI_WHITE + "[Type 6]:" + ColorPrint.ANSI_RESET + " Search by Destination",
      ColorPrint.ANSI_WHITE + "[Type 7]:" + ColorPrint.ANSI_RESET + " Update the time",
      ColorPrint.ANSI_WHITE + "[Type 8]:" + ColorPrint.ANSI_RESET + " Quit Application"};
  }
