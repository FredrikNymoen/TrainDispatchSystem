package edu.ntnu.stud.utility;

/**
 * This enum contains the different responses that the validation methods can return. The validation
 * methods are in the class Validation, and they check if the user input is valid.
 *
 * @author Fredrik Nymoen
 * @version v1.0.0
 */
public enum ValidationResponses {
  VALID(""), //the input is valid
  NO_TRAIN_DEPARTURES("No trains been added yet"), //the train-departure hashMap is empty
  INVALID_TRAIN_NUMBER(
      "The train number has to be a number between 1 and 1000"), //error message for train number
  TRAIN_NUMBER_NOT_EXIST("The train number does not exist"), //error message for train number
  TRAIN_NUMBER_EXIST("The train number already exist"), //error message for train number
  EMPTY_DESTINATION("The destination cannot be empty"), //error message for destination
  INVALID_DESTINATION(
      "The destination needs to only contain letters"), //error message for destination
  DESTINATION_MORE_THAN_15_CHARACTERS(
      ""), //a response that shortens the destination to 15 characters followed by a "."
  EMPTY_LINE("The line cannot be empty"), //error message for line
  TOO_MANY_CHARACTERS_IN_LINE(
      "The line cannot be longer than 4 characters"), //error message for line
  INVALID_LINE("The line can only contain letters and numbers"), //error message for line
  INVALID_TRACK_NUMBER("The track has to be a number between 1 and 100"), //error message for track
  INVALID_TIME_FORMAT(
      "The time must be in HH:MM format (hours 0-23, minutes 0-59)."), // time format error message
  TIME_BEFORE_CURRENT_TIME("The time cannot be before the current time"), //error message for time
  DELAY_TOO_LONG("Train delays must be scheduled before midnight"); //error message for delay

  private final String validationResponse; //the validation response

  /**
   * Constructor for the ValidationResponses enum.
   *
   * @param validationResponse the validation response
   */
  ValidationResponses(String validationResponse) {
    this.validationResponse = validationResponse;
  }

  /**
   * Returns the validation response.
   *
   * @return the validation response as String
   */
  public String getValidationResponse() {
    return validationResponse;
  }
}
