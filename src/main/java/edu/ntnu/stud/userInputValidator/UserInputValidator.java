package edu.ntnu.stud.userInputValidator;

public class UserInputValidator {
  public static boolean isInteger(String input){
    try{
      Integer.parseInt(input);
      return true;
    }
    catch (NumberFormatException e){
      return false;
    }
  }
  public static boolean isLocalTime(String input){
    try{
      String[] time = input.split(":");
      int hour = Integer.parseInt(time[0]);
      int minute = Integer.parseInt(time[1]);
      if (hour<0 || hour>23 || minute<0 || minute>59){
        return false;
      }
      return true;
    }
    catch (NumberFormatException e){
      return false;
    }
  }
  public static boolean isTrack(String input){
    try{
      int track = Integer.parseInt(input);
      if (track<1 || track>4){
        return false;
      }
      return true;
    }
    catch (NumberFormatException e){
      return false;
    }
  }
}
