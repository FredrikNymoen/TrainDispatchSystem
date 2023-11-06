package edu.ntnu.stud.userInputValidator;

import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;
import java.util.stream.Collectors;

public class UserInputValidator {
  private Scanner inputReader;
  private boolean flag;
  private String testInput;

  public UserInputValidator(){
    inputReader = new Scanner(System.in);
    flag = true;
  }

  public int readValidTrack(String test){
    String testInput = inputReader.nextLine();
    flag = true;
    while (flag){
      try {
        if (Integer.parseInt(testInput) > 0){
          flag = false;
        } else {
          throw new NumberFormatException();
        }
      }
      catch (NumberFormatException e){
        System.out.println(test);
        testInput = inputReader.nextLine();
      }
    }
    return Integer.parseInt(testInput);
  }

  public boolean isLocalTime(String input){

    String[] time = input.split(":");
    int hour = Integer.parseInt(time[0]);
    int minute = Integer.parseInt(time[1]);
    if (hour<0 || hour>23 || minute<0 || minute>59){
      return false;
    }
    return true;
  }

  public int readValidTrainNumber(String test, Station station){
    String testInput = inputReader.nextLine();
    flag = true;
    while (flag){
      try {
        int trainNumber = Integer.parseInt(testInput);
        HashMap<Integer, TrainDeparture> departures = station.getDepartures();
        if (departures.containsKey(trainNumber)){
          throw new InvalidTrainNumberException();
        } else {
          flag = false;
        }
      }
      catch (NumberFormatException e){
        //System.out.println(e.getMessage());
        System.out.println(test);

        testInput = inputReader.nextLine();
      }
    }
    return Integer.parseInt(testInput);
  }


  public String readValidString(String test){
    String testInput = inputReader.nextLine();
    flag = true;
    while (flag){
      if (testInput.trim().isEmpty()){
        System.out.println(test);
        testInput = inputReader.nextLine();
      }
      else{
        flag=false;
      }
    }
    return testInput;
  }




}
