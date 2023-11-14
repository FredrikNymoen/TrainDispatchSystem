package edu.ntnu.stud.inputValidator;

public class InvalidTrainNumberException extends RuntimeException{
  public InvalidTrainNumberException(String message){
    super(message);
  }
}
