package edu.ntnu.stud.inputValidator;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.TypeOfTime;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.utility.ValidationResponses;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.logging.*;

public class InputValidator {
  private static final Logger logger = Logger.getLogger(InputValidator.class.getName());

  public ValidationResponses readValidTrack(String track){
    ValidationResponses response;
    try {
      int trackInt = Integer.parseInt(track);
      if (trackInt<=0){
        //throw new NumberFormatException("Track number cannot be negative or zero");
        response = ValidationResponses.WRONG_TRACK_NUMBER;
      }
      else {
        response = ValidationResponses.VALID;
      }
    }
    catch (NumberFormatException e){
      response = ValidationResponses.WRONG_TRACK_NUMBER;
    }
    return response;
  }

  public ValidationResponses readValidLocalTime(String time, Station station, TypeOfTime typeOfTime){
    ValidationResponses response;
    try {
      if (LocalTime.parse(time).isBefore(station.getTime()) && !typeOfTime.equals(TypeOfTime.DELAY)){
        response = ValidationResponses.TIME_BEFORE_CURRENT_TIME;
      } else {
        response = ValidationResponses.VALID;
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
    ValidationResponses response;
    try {
      int trainNumberInt = Integer.parseInt(trainNumber);
      if (checkIfExist && station.checkIfTrainNumberExist(trainNumberInt)){
          response=ValidationResponses.TRAIN_NUMBER_EXIST;
      }
      else{
        response=ValidationResponses.VALID;
      }
    }
    catch(NumberFormatException e){
      response=ValidationResponses.TRAIN_NUMBER_NOT_NUMBER;
    }
    return response;
  }


  public ValidationResponses readValidString(String string, String type){
    ValidationResponses response;
    if (string.trim().isEmpty()){
      if (type.equals("line")){
        response = ValidationResponses.EMPTY_LINE;
      }
      else{
        response = ValidationResponses.EMPTY_DESTINATION;
      }
    }
    else {
      response = ValidationResponses.VALID;
    }
    return response;
  }

}
