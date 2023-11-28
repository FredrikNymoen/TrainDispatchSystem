package edu.ntnu.stud.inputValidator;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.TypeOfTime;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.utility.ValidationResponses;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class InputValidator {

  private final int MAX_TRACKS = 18;
  private final int MAX_TRAIN_NUMBER = 1000;
  private final int MIN_TRAIN_NUMBER = 1;
  private final int MAX_LINE_LENGTH = 4;

  public ValidationResponses readValidTrack(String track){
    ValidationResponses response = ValidationResponses.VALID;
    try {
      if (Integer.parseInt(track)<=0 || Integer.parseInt(track)>MAX_TRACKS){
        response = ValidationResponses.WRONG_TRACK_NUMBER;
      }
    }
    catch (NumberFormatException e){
      response = ValidationResponses.WRONG_TRACK_NUMBER;
    }
    return response;
  }

  public ValidationResponses readValidLocalTime(String time, Station station, TypeOfTime typeOfTime){
    ValidationResponses response = ValidationResponses.VALID;
    try {
      if (LocalTime.parse(time).isBefore(station.getTime()) && !typeOfTime.equals(TypeOfTime.DELAY)){
        response = ValidationResponses.TIME_BEFORE_CURRENT_TIME;
      }
    } catch (DateTimeParseException e) {
      if (e.getMessage().contains("Text '" + time + "' could not be parsed at")) {
        response = ValidationResponses.WRONG_TIME_FORMAT;
      } else {
        response = ValidationResponses.WRONG_HOUR_OR_MINUTE;
      }
    }
    return response;
  }

  public ValidationResponses readValidDelay(TrainDeparture trainDeparture, LocalTime delay) {
    ValidationResponses response = ValidationResponses.VALID;
    int totalHours = delay.getHour() + trainDeparture.getLatestTime().getHour();
    int totalMinutes = delay.getMinute() + trainDeparture.getLatestTime().getMinute();
    if (totalHours + (totalMinutes/60)>=24) {
      response = ValidationResponses.DELAY_TOO_LONG;
    }
    return response;

  }

  public ValidationResponses readValidTrainNumber(String trainNumber, Station station, boolean checkIfExist){
    ValidationResponses response = ValidationResponses.VALID;
    try {
      int trainNumberInt = Integer.parseInt(trainNumber);
      if (checkIfExist && station.checkIfTrainNumberExist(trainNumberInt)){
          response=ValidationResponses.TRAIN_NUMBER_EXIST;
      } else if(trainNumberInt<MIN_TRAIN_NUMBER || trainNumberInt>MAX_TRAIN_NUMBER) {
        response=ValidationResponses.TRAIN_NUMBER_NOT_VALID_NUMBER;
      }
    }
    catch(NumberFormatException e){
      response=ValidationResponses.TRAIN_NUMBER_NOT_VALID_NUMBER;
    }
    return response;
  }


  public ValidationResponses readValidLine(String string){
    ValidationResponses response = ValidationResponses.VALID;
    if (string.trim().isEmpty()){
      response = ValidationResponses.EMPTY_LINE;
    } else if (string.length()>MAX_LINE_LENGTH){
      response = ValidationResponses.TOO_MANY_CHARACTERS_IN_LINE;
    } else if (!string.matches("[a-zA-Z0-9]+")){
      response = ValidationResponses.WRONG_LINE;
    }
    return response;
  }
  
  public ValidationResponses readValidDestination(String string){
    ValidationResponses response = ValidationResponses.VALID;
    if (string.trim().isEmpty()){
      response = ValidationResponses.EMPTY_DESTINATION;
    } else if (!string.matches("[a-zA-Z]+")) {
      response = ValidationResponses.WRONG_DESTINATION;
    }
    return response;
  }

}
