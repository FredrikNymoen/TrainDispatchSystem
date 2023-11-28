package edu.ntnu.stud.utility;

public enum ValidationResponses {
  VALID(""),
  NO_TRAIN_DEPARTURES("No trains been added yet"),
  TRAIN_NUMBER_NOT_VALID_NUMBER("The train number has to be a number between 1 and 1000"),
  TRAIN_NUMBER_NOT_EXIST("The train number does not exist"),
  TRAIN_NUMBER_EXIST("The train number already exist"),
  EMPTY_DESTINATION("The destination cannot be empty"),
  WRONG_DESTINATION("The destination needs to only contain letters"),
  EMPTY_LINE("The line cannot be empty"),
  TOO_MANY_CHARACTERS_IN_LINE("The line cannot be longer than 4 characters"),
  WRONG_LINE("The line can only contain letters and numbers"),
  WRONG_TRACK_NUMBER("The track has to be a number over 0 and under 19"),
  WRONG_TIME_FORMAT("The time has to be in the format HH:MM"),
  WRONG_HOUR_OR_MINUTE("The hour needs to be between 0 and 23 and the minutes needs to be between 0 and 59"),
  TIME_BEFORE_CURRENT_TIME("The time cannot be before the current time"),
  DELAY_TOO_LONG("Train delays must be scheduled before midnight");

  private final String validationRespons;
  ValidationResponses(String validationRespons){
    this.validationRespons = validationRespons;
  }
  public String getValidationRespons(){
    return validationRespons;
  }
}
