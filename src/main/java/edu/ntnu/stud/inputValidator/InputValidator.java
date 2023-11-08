package edu.ntnu.stud.inputValidator;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.Utility;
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
        return Utility.VALID;
      }
    }
    catch (NumberFormatException e){
      return Utility.INVALID;
    }
  }

  public String readValidLocalTime(String time) {
    try {
      LocalTime localTime = LocalTime.parse(time);
      return Utility.VALID;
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
        return Utility.VALID;
      }
    }
    catch (NumberFormatException e){
      return Utility.INVALID;
    }
  }


  public String readValidString(String string){
    try {
      if (string.trim().isEmpty()){
        throw new IllegalArgumentException();
      }
      else {
        return Utility.VALID;
      }
    }
    catch (IllegalArgumentException e){
      // logg feil melding e.getMessage()
      return Utility.INVALID;
    }
  }




}
