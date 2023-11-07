package edu.ntnu.stud.inputValidator;

public class InvalidTrainNumberException extends RuntimeException{
  public InvalidTrainNumberException(){
    super("Train number already exists");
  }
}
