package edu.ntnu.stud.inputValidator;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.logging.*;
import java.util.HashMap;

public class InputValidator {
  private static final Logger logger = Logger.getLogger(InputValidator.class.getName());

  public String readValidTrack(String track){
    String response;
    try {
      int trackInt = Integer.parseInt(track);
      if (trackInt<=0){
        //throw new NumberFormatException("Track number cannot be negative or zero");
        response = Utility.INVALID;
      }
      else {
        response = Utility.VALID;
      }
    }
    catch (NumberFormatException e){
      response = Utility.INVALID;
    }
    return response;
  }

  public String readValidLocalTime(String time, Station station,String typeOfTime) {
    String response="";
    try {
      if (LocalTime.parse(time).isBefore(station.getTime()) && !typeOfTime.equals("delay")){
        response = Utility.TIME_BEFORE_CURRENT_TIME;
      } else {
        response = Utility.VALID;
      }
    } catch (DateTimeParseException e) {
      //logger.log(Level.WARNING, e.getMessage());
      if (e.getMessage().contains("Text '" + time + "' could not be parsed at")) {
        response = Utility.INVALID;
      } else {
        response = Utility.WRONG_HOUR_OR_MINUTE;
      }
    }
    return response;
  }

  public String readValidDelay(TrainDeparture trainDeparture, LocalTime delay) {
    String response = Utility.VALID;
    int totalHours = delay.getHour() + trainDeparture.getLatestTime().getHour();
    int totalMinutes = delay.getMinute() + trainDeparture.getLatestTime().getMinute();
    if (totalHours + (totalMinutes/60)>=24) {
      response = Utility.INVALID;
    }
    return response;
  }

  public String readValidTrainNumber(String trainNumber, Station station, boolean checkIfExist){
    String response;
    try {
      int trainNumberInt = Integer.parseInt(trainNumber);
      if (checkIfExist && station.checkIfTrainNumberExist(trainNumberInt)){
          response=Utility.TRAIN_NUMBER_EXISTS;
      }
      else{
        response=Utility.VALID;
      }
    }
    catch(NumberFormatException e){
      response=Utility.INVALID;
    }
    return response;
  }


  public String readValidString(String string){
    String response;
    try {
      if (string.trim().isEmpty()){
        throw new IllegalArgumentException();
      }
      else {
        response = Utility.VALID;
      }
    }
    catch (IllegalArgumentException e){
      // logg feil melding e.getMessage()
      response = Utility.INVALID;
    }
    return response;
  }

}
