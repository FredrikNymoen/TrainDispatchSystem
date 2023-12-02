package edu.ntnu.stud.inputvalidator;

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

  /**
   * Validates the input for track.
   *
   * @param track the track the user wants to set the train to
   * @return Enum based on input
   *     ({@link ValidationResponses#VALID} or {@link ValidationResponses#INVALID_TRACK_NUMBER})
   */
  public ValidationResponses readValidTrack(String track) {
    int maxTracks = 100; //the maximum number of tracks
    ValidationResponses response = ValidationResponses.VALID;

    try {
      if (Integer.parseInt(track) <= 0 || Integer.parseInt(track)
          > maxTracks) { //if the user sets the track outside 1-100.
        response = ValidationResponses.INVALID_TRACK_NUMBER;
      }
    } catch (NumberFormatException e) { //sets the track to something that is not a number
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
   * @return an enum based on the input
   *     ({@link ValidationResponses#VALID},
   *     {@link ValidationResponses#INVALID_TIME_FORMAT} or
   *     {@link ValidationResponses#TIME_BEFORE_CURRENT_TIME})
   */
  public ValidationResponses readValidLocalTime(String time, LocalTime currentTime,
      TypeOfTime typeOfTime) {
    ValidationResponses response = ValidationResponses.VALID;
    try {
      if (time.length()
          > 5) { //writes something like 20:20:20 to add seconds
        response = ValidationResponses.INVALID_TIME_FORMAT;
      } else if (LocalTime.parse(time).isBefore(currentTime) && !typeOfTime.equals(
          TypeOfTime.DELAY)) { //tries to set the departure time or new time before the current time
        response = ValidationResponses.TIME_BEFORE_CURRENT_TIME;
      }
    } catch (DateTimeParseException e) {
      response = ValidationResponses.INVALID_TIME_FORMAT;
    }
    return response;
  }

  /**
   * Checks if the user tries to delay the train past midnight.
   * The delay input will always be in the format "hh:mm" as validated by
   *     {@link #readValidLocalTime(String, LocalTime, TypeOfTime)} before this method is called.
   *
   * @param departureTime the departure time of the train
   * @param delay         the delay of the train
   * @return a ValidationResponses enum based on the input
   *     ({@link ValidationResponses#VALID} or {@link ValidationResponses#DELAY_TOO_LONG})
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
   * @param makingNewTrainDeparture If true, method gives error if train number exists.
   * @return a ValidationResponses enum based on the input
   *     ({@link ValidationResponses#VALID},
   *     {@link ValidationResponses#INVALID_TRAIN_NUMBER} or
   *     {@link ValidationResponses#TRAIN_NUMBER_EXIST})
   */
  public ValidationResponses readValidTrainNumber(String trainNumber, Station station,
      boolean makingNewTrainDeparture) {
    int maxTrainNumber = 1000; //the maximum number of train number
    int minTrainNumber = 1; //the minimum number of train number
    ValidationResponses response = ValidationResponses.VALID;

    try {
      int trainNumberInt = Integer.parseInt(trainNumber);
      if (makingNewTrainDeparture && station.checkIfTrainNumberExist(
          trainNumberInt)) { //tries to make a new train departure and train number already exist
        response = ValidationResponses.TRAIN_NUMBER_EXIST;
      } else if (trainNumberInt < minTrainNumber || trainNumberInt
          > maxTrainNumber) { //tries to set a train number that is not between 1 and 1000
        response = ValidationResponses.INVALID_TRAIN_NUMBER;
      }
    } catch (NumberFormatException e) { //tries to set train number to something that isn't a number
      response = ValidationResponses.INVALID_TRAIN_NUMBER;
    }
    return response;
  }

  /**
   * Validates the input for line.
   *
   * @param string the line the user wants to set the train to
   * @return a ValidationResponses enum based on the input
   *     ({@link ValidationResponses#VALID},
   *     {@link ValidationResponses#EMPTY_LINE},
   *     {@link ValidationResponses#TOO_MANY_CHARACTERS_IN_LINE} or
   *     {@link ValidationResponses#INVALID_LINE})
   */
  public ValidationResponses readValidLine(String string) {
    int maxLineLength = 4; //the maximum length of a line
    ValidationResponses response = ValidationResponses.VALID;

    if (string.trim().isEmpty()) { //if the user only writes spaces or nothing
      response = ValidationResponses.EMPTY_LINE;
    } else if (string.length() > maxLineLength) { //if the user writes more than 4 characters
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
   * @return a ValidationResponses enum based on the input
   *     ({@link ValidationResponses#VALID},
   *     {@link ValidationResponses#EMPTY_DESTINATION},
   *     {@link ValidationResponses#INVALID_DESTINATION} or
   *     {@link ValidationResponses#DESTINATION_MORE_THAN_15_CHARACTERS})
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
