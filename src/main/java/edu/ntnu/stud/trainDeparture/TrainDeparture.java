package edu.ntnu.stud.trainDeparture;

import java.time.LocalTime;

public class TrainDeparture {
  private int track;
  private String line;
  private int trainNumber;
  private String destination;
  private LocalTime departureTime;
  private String delay;

  public TrainDeparture(int track, String line, int trainNumber, String destination,
      LocalTime departureTime) {
    this.track = track;
    this.line = line;
    this.trainNumber = trainNumber;
    this.destination = destination;
    this.departureTime = departureTime;
    this.delay = "00:00";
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

  public String getDelay() {
    return delay;
  }

  public void setDelay(String deplay) {
    this.delay = deplay;
  }
}
