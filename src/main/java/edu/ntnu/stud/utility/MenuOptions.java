package edu.ntnu.stud.utility;

/**
 * This enum contains the options for the user on the main menu.
 *
 * @author Fredrik Nymoen
 * @version v1.0.0
 */
public enum MenuOptions {
  SHOW_DEPARTURES("1"), //shows all the train departures
  SET_DEPARTURE("2"), //sets a train departure
  SET_TRACK("3"), //sets the track for a train departure
  SET_DELAY("4"), //sets the delay for a train departure
  SEARCH_TRAIN_BY_NUMBER("5"), //searches for train by train number
  SEARCH_TRAIN_BY_DESTINATION("6"), //searches for trains by destination
  UPDATE_TIME("7"), //updates the time
  QUIT("8"), //quits the application
  INVALID_INPUT(""); //invalid number

  private final String actionNumber; //the number for the action

  /**
   * Constructor for the MenuOptions enum.
   *
   * @param actionNumber the number for the action
   */
  MenuOptions(String actionNumber) {
    this.actionNumber = actionNumber;
  }

  /**
   * Returns the number for the action.
   *
   * @return the number for the action as String
   */
  public String getNumber() {
    return actionNumber;
  }
}