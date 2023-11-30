package edu.ntnu.stud.station;

import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;


/**
 * Station class is responsible for containing the train departures and the current time.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 * @see TrainDeparture
 */
public class Station {

  private LocalTime time = LocalTime.parse("00:00"); //the current time. Default is 00:00.
  private HashMap<Integer, TrainDeparture> departures; //the trains that are departing from the station is stored in a HashMap

  /**
   * Constructor for Station. Initializes the HashMap departures.
   */
  public Station() {
    departures = new HashMap<>();
  }

  /**
   * Makes a new TrainDeparture object and puts it in the HashMap departures.
   *
   * @param trainNumber   the trains number
   * @param destination   the trains destination
   * @param line          the line the train is on
   * @param departureTime the trains departure time
   */
  public void setDeparture(int trainNumber, String destination, String line,
      LocalTime departureTime) {
    TrainDeparture trainDeparture = new TrainDeparture(line, trainNumber, destination,
        departureTime);
    departures.put(trainNumber, trainDeparture);
  }

  /**
   * Returns the current time
   *
   * @return the current time as LocalTime
   */
  public LocalTime getTime() {
    return time;
  }

  /**
   * Updates the current time
   *
   * @param time the new time
   */
  public void setTime(LocalTime time) {
    this.time = time;
  }

  /**
   * sets the track for a train
   *
   * @param trainNumber the trains number
   * @param track       the track the train is set to
   */
  public void setTrackForTrain(int trainNumber, int track) {
    departures.get(trainNumber).setTrack(track);
  }

  /**
   * sets the delay for a train
   *
   * @param trainNumber the trains number
   * @param delay       the delay to the train
   */
  public void setDelayForTrain(int trainNumber, LocalTime delay) {
    departures.get(trainNumber).setDelay(delay);
  }

  /**
   * Gets the train departure with the given train number
   *
   * @param trainNumber the trains number
   * @return the TrainDeparture object with the given train number
   */
  public TrainDeparture getTrainDeparture(int trainNumber) {
    return departures.get(trainNumber);
  }

  /**
   * Makes the departures HashMap into a sorted iterator by departure time, and filtered by
   * destination and returns it.
   *
   * @param destination the destination the user wants to search for
   * @return an iterator that are sorted and filtered by destination
   */
  public Iterator<TrainDeparture> searchForTrainByDestination(String destination) {
    return departures.values().stream() // Convert to stream
        .filter(traindeparture -> !traindeparture.getDepartureTime()
            .isBefore(time)) //filtrerer ut alle avganger som er før klokken
        .filter(traindeparture -> traindeparture.getDestination()
            .equals(destination)) // Filter by destination
        .sorted(Comparator.comparing(
            TrainDeparture::getDepartureTime)) // Sort by the train departures original departure time
        .toList() // Collect into a list
        .iterator(); // Obtain iterator from the list
  }

  /**
   * Makes the departures HashMap into a sorted iterator by departure time and returns it.
   *
   * @return an iterator that are sorted by departure time
   */
  public Iterator<TrainDeparture> getSortedDepartures() {
    return departures.values().stream() // Convert to stream
        .filter(traindeparture -> !traindeparture.getDepartureTime()
            .isBefore(time)) //filtrerer ut alle avganger som er før klokken
        .sorted(Comparator.comparing(
            TrainDeparture::getDepartureTime)) // Sort by the train departures original departure time
        .toList() // Collect into a list
        .iterator(); // Obtain iterator from the list
  }

  /**
   * Checks if the train number exists in the departures HashMap
   *
   * @param trainNumber the trains number
   * @return true if the train number exists in the departures HashMap, false if not
   */
  public boolean checkIfTrainNumberExist(int trainNumber) {
    return departures.containsKey(trainNumber);
  }

  /**
   * Checks if the train with the given train number has departed
   *
   * @param trainNumber the trains number
   * @return true if the train with the given train number has departed, false if not
   */
  public boolean checkIfTrainHasDeparted(int trainNumber) {
    return departures.get(trainNumber).getLatestTime().isBefore(time);
  }
}
