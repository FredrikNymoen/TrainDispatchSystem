package edu.ntnu.stud.userInputValidator;

public class InvalidTrainNumberException extends RuntimeException{
  public InvalidTrainNumberException(){
    super("Train number already exists");
  }
}
