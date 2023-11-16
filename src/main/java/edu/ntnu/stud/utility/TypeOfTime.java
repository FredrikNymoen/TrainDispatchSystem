package edu.ntnu.stud.utility;

public enum TypeOfTime {
  DEPARTURE_TIME("departure time"),
  DELAY("delay"),
  NEW_TIME("new time");
  private String typeOfTime;
  TypeOfTime(String typeOfTime){
    this.typeOfTime = typeOfTime;
  }
  public String getTypeOfTime(){
    return typeOfTime;
  }
}
