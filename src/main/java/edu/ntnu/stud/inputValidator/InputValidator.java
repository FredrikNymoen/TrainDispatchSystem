package edu.ntnu.stud.inputValidator;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.TypeOfTime;
import edu.ntnu.stud.utility.ValidationResponses;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/**
 * InputValidator class is responsible for validating user input. It validates the input for track,
 * time, delay, train number, line and destination.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 */
public class InputValidator {

  private final int MAX_TRACKS = 100; //the maximum number of tracks
  private final int MAX_TRAIN_NUMBER = 1000; //the maximum number of train number
  private final int MIN_TRAIN_NUMBER = 1; //the minimum number of train number
  private final int MAX_LINE_LENGTH = 4; //the maximum length of a line

  /**
   * Validates the input for track.
   *
   * @param track the track the user wants to set the train to
   * @return a ValidationResponses enum based on the input ({@link ValidationResponses#VALID} or {@link ValidationResponses#INVALID_TRACK_NUMBER})
   */
  public ValidationResponses readValidTrack(String track) {
    ValidationResponses response = ValidationResponses.VALID;
    try {
      if (Integer.parseInt(track) <= 0 || Integer.parseInt(track)
          > MAX_TRACKS) { //if the user tries to set the track to a number that is not between 1 and 100
        response = ValidationResponses.INVALID_TRACK_NUMBER;
      }
    } catch (
        NumberFormatException e) { //if the user tries to set the track to something that is not a number
      response = ValidationResponses.INVALID_TRACK_NUMBER;
    }
    return response;
  }

  /**
   * Validates the input for everything that has to do with time.
   *
   * @param time        the time the user wants the departure time, new time or delay to be set to.
   * @param currentTime the current time.
   * @param typeOfTime  the type of time the user wants to set (departure time, new time or delay).
   * @return a ValidationResponses enum based on the input ({@link ValidationResponses#VALID}, {@link ValidationResponses#INVALID_TIME_FORMAT} or {@link ValidationResponses#TIME_BEFORE_CURRENT_TIME})
   */
  public ValidationResponses readValidLocalTime(String time, LocalTime currentTime,
      TypeOfTime typeOfTime) {
    ValidationResponses response = ValidationResponses.VALID;
    try {
      if (time.length()
          > 5) { //if user tries to write something like 20:20:20 to add seconds, something that I don't support
        response = ValidationResponses.INVALID_TIME_FORMAT;
      } else if (LocalTime.parse(time).isBefore(currentTime) && !typeOfTime.equals(
          TypeOfTime.DELAY)) { //if the user tries to set the departure time or new time to a time before the current time
        response = ValidationResponses.TIME_BEFORE_CURRENT_TIME;
      }
    } catch (DateTimeParseException e) {
      response = ValidationResponses.INVALID_TIME_FORMAT;
    }
    return response;
  }

  /**
   * Checks if the user tries to delay the train past midnight.
   * <p>
   * The delay input will always be on the right format "hh:mm", because the method {@link #readValidLocalTime(String, LocalTime, TypeOfTime)} checks if the input is on the right format before this method is called.
   *
   * @param departureTime the departure time of the train
   * @param delay         the delay of the train
   * @return a ValidationResponses enum based on the input ({@link ValidationResponses#VALID} or {@link ValidationResponses#DELAY_TOO_LONG})
   */
  public ValidationResponses readValidDelay(LocalTime departureTime, LocalTime delay) {
    ValidationResponses response = ValidationResponses.VALID;
    int totalHours = delay.getHour() + departureTime.getHour();
    int totalMinutes = delay.getMinute() + departureTime.getMinute();
    if (totalHours + (totalMinutes / 60)
        >= 24) { //if the user tries to delay the train past midnight
      response = ValidationResponses.DELAY_TOO_LONG;
    }
    return response;

  }

  /**
   * Validates the input for train number.
   *
   * @param trainNumber  the train number the user wants to set the train to
   * @param station      the station the train is on
   * @param makingNewTrainDeparture if true, the method will give an error message if the train number already
   *                     exist.
   * @return a ValidationResponses enum based on the input ({@link ValidationResponses#VALID}, {@link ValidationResponses#INVALID_TRAIN_NUMBER} or {@link ValidationResponses#TRAIN_NUMBER_EXIST})
   */
  public ValidationResponses readValidTrainNumber(String trainNumber, Station station,
      boolean makingNewTrainDeparture) {
    ValidationResponses response = ValidationResponses.VALID;
    try {
      int trainNumberInt = Integer.parseInt(trainNumber);
      if (makingNewTrainDeparture && station.checkIfTrainNumberExist(
          trainNumberInt)) { //if the user tries to make a new train departure with a train number that already exist
        response = ValidationResponses.TRAIN_NUMBER_EXIST;
      } else if (trainNumberInt < MIN_TRAIN_NUMBER || trainNumberInt
          > MAX_TRAIN_NUMBER) { //if the user tries to set the train number to a number that is not between 1 and 1000
        response = ValidationResponses.INVALID_TRAIN_NUMBER;
      }
    } catch (
        NumberFormatException e) { //if the user tries to set the train number to something that is not a number
      response = ValidationResponses.INVALID_TRAIN_NUMBER;
    }
    return response;
  }

  /**
   * Validates the input for line.
   *
   * @param string the line the user wants to set the train to
   * @return a ValidationResponses enum based on the input ({@link ValidationResponses#VALID}, {@link ValidationResponses#EMPTY_LINE}, {@link ValidationResponses#TOO_MANY_CHARACTERS_IN_LINE} or {@link ValidationResponses#INVALID_LINE})
   */
  public ValidationResponses readValidLine(String string) {
    ValidationResponses response = ValidationResponses.VALID;
    if (string.trim().isEmpty()) { //if the user only writes spaces or nothing
      response = ValidationResponses.EMPTY_LINE;
    } else if (string.length() > MAX_LINE_LENGTH) { //if the user writes more than 4 characters
      response = ValidationResponses.TOO_MANY_CHARACTERS_IN_LINE;
    } else if (!string.matches(
        "[a-zA-ZæøåÆØÅ0-9]+")) { //if the user writes anything else than letters or numbers
      response = ValidationResponses.INVALID_LINE;
    }
    return response;
  }

  /**
   * Validates the input for destination.
   *
   * @param string the destination the user wants to set the train to
   * @return a ValidationResponses enum based on the input ({@link ValidationResponses#VALID}, {@link ValidationResponses#EMPTY_DESTINATION}, {@link ValidationResponses#INVALID_DESTINATION} or {@link ValidationResponses#DESTINATION_MORE_THAN_15_CHARACTERS})
   */
  public ValidationResponses readValidDestination(String string) {
    ValidationResponses response = ValidationResponses.VALID;
    if (string.trim().isEmpty()) { //if the user only writes spaces or nothing
      response = ValidationResponses.EMPTY_DESTINATION;
    } else if (!string.matches("[a-zA-ZæøåÆØÅ]+")) { //if the user writes anything else than letters
      response = ValidationResponses.INVALID_DESTINATION;
    } else if (string.length() > 15) { //if the user writes more than 15 characters
      response = ValidationResponses.DESTINATION_MORE_THAN_15_CHARACTERS;
    }
    return response;
  }

}
