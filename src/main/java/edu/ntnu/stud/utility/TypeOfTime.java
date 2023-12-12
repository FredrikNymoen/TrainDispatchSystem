package edu.ntnu.stud.utility;

/**
 * This enum contains the different types of time that the user can set.
 *
 * @author Fredrik Nymoen
 * @version v1.0.0
 */
public enum TypeOfTime {
  DEPARTURE_TIME("departure time"), //the time the train is supposed to depart
  DELAY("delay"), //the delay for the train
  NEW_TIME("new time"); //the new time on the day
  private final String typeTime;

  /**
   * Constructor for TypeOfTime.
   *
   * @param typeOfTime the type of time.
   */
  TypeOfTime(String typeOfTime) {
    this.typeTime = typeOfTime;
  }

  /**
   * Returns the type of time.
   *
   * @return the type of time as String
   */
  public String getTypeTime() {
    return typeTime;
  }
}
