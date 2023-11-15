/**
 * TrainDeparture class is responsible for holding information about a train departure.
 * It holds information about the track, line, train number, destination, departure time and delay.
 */

package edu.ntnu.stud.trainDeparture;
import java.time.LocalTime;

public class TrainDeparture {
  private int track; //4
  private String line; //RE30, 999, 340
  private int trainNumber; //61,63,
  private String destination;
  private LocalTime departureTime;
  private LocalTime delay;
  //private LocalTime newDepartureTime=LocalTime.parse("00:00");

  public TrainDeparture(String line, int trainNumber, String destination,
      LocalTime departureTime) {
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.departureTime = departureTime;
    this.delay = LocalTime.parse("00:00");
    this.track = -1;
  }

  public int getTrack() {
    return track;
  }

  public void setTrack(int track) {
    this.track = track;
  }

  public String getLine() {
    return line;
  }

  public void setLine(String line) {
    this.line = line;
  }

  public int getTrainNumber() {
    return trainNumber;
  }

  public void setTrainNumber(int trainNumber) {
    this.trainNumber = trainNumber;
  }

  public String getDestination() {
    return destination;
  }

  public void setDestination(String destination) {
    this.destination = destination;
  }

  public LocalTime getDepartureTime() {
    return departureTime;
  }

  public void setDepartureTime(LocalTime departureTime) {
    this.departureTime = departureTime;
  }

  public LocalTime getDelay() {
    return delay;
  }

  public void setDelay(LocalTime delay) {
    this.delay = this.delay.plusHours(delay.getHour()).plusMinutes(delay.getMinute());
  }

  public LocalTime getNewDepartureTime(){
    return this.departureTime.plusHours(this.delay.getHour()).plusMinutes(this.delay.getMinute());
  }

  public LocalTime getLatestTime() {
    LocalTime laterTime = getDepartureTime();
    if (getNewDepartureTime().isAfter(getDepartureTime())) {
      laterTime=getNewDepartureTime();
    }
    return laterTime;
  }
}
