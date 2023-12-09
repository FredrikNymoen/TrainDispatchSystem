package edu.ntnu.stud.station;

import static org.junit.jupiter.api.Assertions.*;

import edu.ntnu.stud.traindeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.Iterator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for the {@link Station} class.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 */
class StationTest {

  private Station station;

  /**
   * Called before every test case method.
   * <p>
   * Initializes the {@link Station} object. Adds a {@link TrainDeparture} object to the station.
   */
  @BeforeEach
  void setUp() {
    station = new Station();
    station.setDeparture(1, "Oslo", "L1", LocalTime.of(10,0));
  }

  /**
   * Checks if the {@link Station#setDeparture(int, String, String, LocalTime)} method adds a {@link TrainDeparture} object to the station.
   */
  @Test
  void positiveSetDeparture() {
    assertTrue(station.getSortedDepartures().hasNext(), "Positive setDeparture: TrainDeparture added to the station.");
  }

  /**
   * Checks if the {@link Station#setDeparture(int, String, String, LocalTime)} method adds a {@link TrainDeparture} object to the station.
   */
  @Test
  void negativeSetDeparture() {
    station.setDeparture(2, "Oslo", "L1", LocalTime.of(20,0));
    int count=0;
    Iterator<TrainDeparture> iterator = station.getSortedDepartures();
    while(iterator.hasNext()) {
      iterator.next();
      count++;
    }
    assertNotEquals(1, count, "Negative setDeparture: TrainDeparture not added to the station.");
  }

  /**
   * Checks if you get the current time from the {@link Station#getTime()} method.
   */
  @Test
  void getTime() {
    assertEquals(LocalTime.parse("00:00"), station.getTime(), "Get current time: Returns the default time.");
  }

  /**
   * Tests if the {@link Station#setTime(LocalTime)} method updates the time.
   */
  @Test
  void positiveSetTime() {
    station.setTime(LocalTime.parse("10:00"));
    assertEquals(LocalTime.parse("10:00"), station.getTime(), "Positive setTime: Updates the time.");
  }

  /**
   * Tests if the {@link Station#setTime(LocalTime)} method updates the time.
   */
  @Test
  void negativeSetTime() {
    station.setTime(LocalTime.parse("10:00"));
    assertNotEquals(LocalTime.parse("00:00"), station.getTime(), "Negative setTime: Time not updated correctly.");
  }

  /**
   * Tests if the {@link Station#setTrackForTrain(int, int)} method sets the track for a train.
   */
  @Test
  void positiveSetTrackForTrain() {
    station.setTrackForTrain(1, 1);
    assertEquals(1, station.getTrainDeparture(1).getTrack(), "Positive setTrackForTrain: Track set for a train.");
  }

  /**
   * Tests if the {@link Station#setTrackForTrain(int, int)} method sets the track for a train.
   */
  @Test
  void negativeSetTrackForTrain() {
    station.setTrackForTrain(1, 1);
    assertNotEquals(-1, station.getTrainDeparture(1).getTrack(), "Negative setTrackForTrain: Track not set correctly for a train.");
  }

  /**
   * Tests if the {@link Station#setDelayForTrain(int, LocalTime)} method sets the delay for a train.
   */
  @Test
  void positiveSetDelayForTrain() {
    station.setDelayForTrain(1, LocalTime.of(0, 30));
    assertEquals(LocalTime.of(0, 30), station.getTrainDeparture(1).getDelay(), "Positive setDelayForTrain: Delay set for a train.");
  }

  /**
   * Tests if the {@link Station#setDelayForTrain(int, LocalTime)} method sets the delay for a train.
   */
  @Test
  void negativeSetDelayForTrain() {
    station.setDelayForTrain(1, LocalTime.of(0, 30));
    assertNotEquals(LocalTime.of(1, 0), station.getTrainDeparture(1).getDelay(), "Negative setDelayForTrain: Delay not set correctly for a train.");
  }

  /**
   * Checks if the {@link Station#getTrainDeparture(int)} method returns the correct {@link TrainDeparture} object.
    */
  @Test
  void getTrainDeparture() {
    station.setDeparture(2, "Trondheim", "L1", LocalTime.of(10,0));
    assertEquals("Trondheim", station.getTrainDeparture(2).getDestination(), "GetTrainDeparture: Returns correct TrainDeparture object.");
  }

  /**
   * Checks if the {@link Station#searchForTrainByDestination(String)} method returns the {@link TrainDeparture} object that matches the destination.
   */
  @Test
  void searchForTrainByDestination() {
    station.setDeparture(2, "Oslo", "RE30", LocalTime.of(21,0));
    int count = 0;
    Iterator<TrainDeparture> iterator = station.searchForTrainByDestination("Oslo");
    while(iterator.hasNext()) {
      iterator.next();
      count++;
    }
    assertEquals(2, count, "SearchForTrainByDestination: Returns correct number of TrainDeparture objects for a destination.");
  }

  /**
   * Checks if the {@link Station#getSortedDepartures()} method returns an iterator with {@link TrainDeparture} objects sorted by departure time that departs after the current time.
   */
  @Test
  void getSortedDepartures() {
    station.setTime(LocalTime.of(7,0));
    station.setDeparture(2, "Oslo", "RE30", LocalTime.of(21,0));
    station.setDeparture(3, "Bergen", "RE10", LocalTime.of(5,0));
    Iterator<TrainDeparture> iterator = station.getSortedDepartures();
    assertEquals(1, iterator.next().getTrainNumber(), "GetSortedDepartures: Returns correct TrainDeparture object sorted by departure time.");
  }

  /**
   * Checks if the {@link Station#checkIfTrainNumberExist(int)} method returns true if the train number exists.
   */
  @Test
  void checkIfTrainNumberExist() {
    assertTrue(station.checkIfTrainNumberExist(1), "CheckIfTrainNumberExist: Returns true for an existing train number.");
  }

  /**
   * Checks if {@link Station#checkIfTrainHasDeparted(int)} method returns true if the train has departed.
   */
  @Test
  void checkIfTrainHasDeparted() {
    station.setTime(LocalTime.of(20,0));
    assertTrue(station.checkIfTrainHasDeparted(1), "CheckIfTrainHasDeparted: Returns true for a train that has departed.");
  }
}