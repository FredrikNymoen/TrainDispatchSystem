package edu.ntnu.stud.inputValidator;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.HashMap;

public class InputValidator {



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

  public String readValidLocalTime(String time) {
    String response;
    try {
      LocalTime.parse(time);
      response = Utility.VALID;
    } catch (DateTimeParseException | IllegalArgumentException e) {
      response = Utility.INVALID;
    }
    return response;
  }

  public String readValidTrainNumber(String trainNumber, Station station, boolean checkIfExist){
    String response;
    try {
      int trainNumberInt = Integer.parseInt(trainNumber);
      if (checkIfExist && station.getDepartures().containsKey(trainNumberInt)){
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
