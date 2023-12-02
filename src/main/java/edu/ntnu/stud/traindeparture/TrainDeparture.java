
package edu.ntnu.stud.traindeparture;

import java.time.LocalTime;

/**
 * TrainDeparture class is responsible for holding information about a train departure. It holds
 * information about the track, line, train number, destination, departure time and delay.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 */
public class TrainDeparture {

  private int track = -1; //the track the train is on
  private String line = ""; //the train departures line (F.eks L1,L2,RE30)
  private int trainNumber; //the train number is unique for each train
  private String destination = ""; //the trains destination
  private LocalTime departureTime = null; //the trains departure time
  private LocalTime delay = LocalTime.parse("00:00"); //the trains delay

  /**
   * Constructor for TrainDeparture.
   *
   * @param line          the line the train is on
   * @param trainNumber   the trains number
   * @param destination   the trains destination
   * @param departureTime the trains departure time
   */
  public TrainDeparture(String line, int trainNumber, String destination,
      LocalTime departureTime) {
    setLine(line);
    setTrainNumber(trainNumber);
    setDestination(destination);
    setDepartureTime(departureTime);
  }

  /**
   * Returns the track the train is on.
   *
   * @return the track the train is on
   */
  public int getTrack() {
    return track;
  }

  /**
   * Sets the track the train is on.
   *
   * @param track the track the train is on
   */
  public void setTrack(int track) {
    this.track = track;
  }

  /**
   * Returns the line to the train.
   *
   * @return the line to the train
   */
  public String getLine() {
    return line;
  }

  /**
   * Sets the line to the train.
   *
   * @param line the line to the train
   */
  public void setLine(String line) {
    this.line = line;
  }

  /**
   * Returns the trains number.
   *
   * @return the trains number
   */
  public int getTrainNumber() {
    return trainNumber;
  }

  /**
   * Sets the trains number.
   *
   * @param trainNumber the trains number
   */
  public void setTrainNumber(int trainNumber) {
    this.trainNumber = trainNumber;
  }

  /**
   * Returns the trains destination.
   *
   * @return the trains destination
   */
  public String getDestination() {
    return destination;
  }

  /**
   * Sets the trains destination.
   *
   * @param destination the trains destination
   */
  public void setDestination(String destination) {
    this.destination = destination;
  }

  /**
   * Returns the trains departure time.
   *
   * @return the trains departure time
   */
  public LocalTime getDepartureTime() {
    return departureTime;
  }

  /**
   * Sets the trains departure time.
   *
   * @param departureTime the trains departure time
   */
  public void setDepartureTime(LocalTime departureTime) {
    this.departureTime = departureTime;
  }

  /**
   * Returns the trains delay.
   *
   * @return the trains delay as a LocalTime object.
   */
  public LocalTime getDelay() {
    return delay;
  }

  /**
   * Sets the trains delay.
   *
   * @param delay the trains delay as a LocalTime object.
   */
  public void setDelay(LocalTime delay) {
    this.delay = this.delay.plusHours(delay.getHour()).plusMinutes(delay.getMinute());
  }

  /**
   * Returns the trains latest time. If the train is delayed, the latest time is the departure time
   * plus the delay.
   *
   * @return the trains latest time as a LocalTime object.
   */
  public LocalTime getLatestTime() {
    LocalTime laterTime = departureTime;
    LocalTime delayedDepartureTime = departureTime.plusHours(delay.getHour())
        .plusMinutes(delay.getMinute());
    if (delayedDepartureTime.isAfter(departureTime)) { //if the train is delayed
      laterTime = delayedDepartureTime;
    }
    return laterTime;
  }

}
