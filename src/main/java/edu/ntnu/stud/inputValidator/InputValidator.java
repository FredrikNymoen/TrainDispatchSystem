package edu.ntnu.stud.inputValidator;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.stringUtility.StringUtility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.HashMap;

public class InputValidator {



  public String readValidTrack(String track){
    try {
      int trackInt = Integer.parseInt(track);
      if (trackInt<=0){
        throw new NumberFormatException("Track number cannot be negative or zero");
      }
      else {
        return StringUtility.VALID;
      }
    }
    catch (NumberFormatException e){
      return "Invalid track number: " + e.getMessage();
    }
  }

  public String readValidLocalTime(String time) {
    try {
      LocalTime localTime = LocalTime.parse(time);
      return StringUtility.VALID;
    } catch (DateTimeParseException | IllegalArgumentException e) {
      return e.getMessage();
    }
  }

  public String readValidTrainNumber(String trainNumber, Station station, boolean checkIfExist){
    try {
      int trainNumberInt = Integer.parseInt(trainNumber);
      HashMap<Integer, TrainDeparture> departures = station.getDepartures();
      if (checkIfExist && departures.containsKey(trainNumber)){
        throw new InvalidTrainNumberException();
      } else {
        return StringUtility.VALID;
      }
    }
    catch (NumberFormatException e){
      return e.getMessage();
    }
  }


  public String readValidString(String string){
    try {
      if (string.trim().isEmpty()){
        throw new IllegalArgumentException("Input string cannot be empty");
      }
      else {
        return StringUtility.VALID;
      }
    }
    catch (IllegalArgumentException e){
      return e.getMessage();
    }
  }




}
