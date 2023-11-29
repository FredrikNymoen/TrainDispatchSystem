package edu.ntnu.stud.utility;

/**
 * This enum contains the different responses that the validation methods can return.
 * The validation methods are in the class Validation, and they check if the user input is valid.
 */
public enum ValidationResponses {
  VALID(""), //the input is valid
  NO_TRAIN_DEPARTURES("No trains been added yet"), //the train-departure hashMap is empty
  TRAIN_NUMBER_NOT_VALID_NUMBER("The train number has to be a number between 1 and 1000"), //error message for train number
  TRAIN_NUMBER_NOT_EXIST("The train number does not exist"), //error message for train number
  TRAIN_NUMBER_EXIST("The train number already exist"), //error message for train number
  EMPTY_DESTINATION("The destination cannot be empty"), //error message for destination
  WRONG_DESTINATION("The destination needs to only contain letters"), //error message for destination
  EMPTY_LINE("The line cannot be empty"), //error message for line
  TOO_MANY_CHARACTERS_IN_LINE("The line cannot be longer than 4 characters"), //error message for line
  WRONG_LINE("The line can only contain letters and numbers"), //error message for line
  WRONG_TRACK_NUMBER("The track has to be a number between 0 and 100"), //error message for track
  WRONG_TIME_FORMAT("The time has to be in the format HH:MM"), //error message for time
  WRONG_HOUR_OR_MINUTE("The hour needs to be between 0 and 23 and the minutes needs to be between 0 and 59"), //error message for time
  TIME_BEFORE_CURRENT_TIME("The time cannot be before the current time"), //error message for time
  DELAY_TOO_LONG("Train delays must be scheduled before midnight"); //error message for delay

  private final String validationRespons; //the validation response

  /**
   * Constructor for the ValidationResponses enum.
   *
   * @param validationRespons the validation response
   */
  ValidationResponses(String validationRespons){
    this.validationRespons = validationRespons;
  }

  /**
   * Returns the validation response.
   *
   * @return the validation response as String
   */
  public String getValidationRespons(){
    return validationRespons;
  }
}
