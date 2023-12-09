package edu.ntnu.stud.traindeparture;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalTime;

/**
 * Tests for the {@link TrainDeparture} class.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 */
class TrainDepartureTest {
  private TrainDeparture trainDeparture;

  /**
   * Set up a {@link TrainDeparture} object with initial values for testing.
   */
  @BeforeEach
  void setUp() {
    trainDeparture = new TrainDeparture("RE30", 61, "Destination", LocalTime.of(8, 0));
  }

  /**
   * Checks if the {@link TrainDeparture#getTrack()} method returns the correct track.
   */
  @Test
  void getTrack() {
    assertEquals(-1, trainDeparture.getTrack(), "GetTrack: Returns the correct track.");
  }

  /**
   * Positive test to check if the {@link TrainDeparture#setTrack(int)} method sets the track.
   */
  @Test
  void positiveSetTrack() {
    trainDeparture.setTrack(4);
    assertEquals(4, trainDeparture.getTrack(), "Positive setTrack: Track set.");
  }

  /**
   * Negative test to check if the {@link TrainDeparture#setTrack(int)} method sets the track.
   */
  @Test
  void negativeSetTrack() {
    trainDeparture.setTrack(4);
    assertNotEquals(-1, trainDeparture.getTrack(), "Negative setTrack: Track not set correctly.");
  }

  /**
   * Checks if the {@link TrainDeparture#getLine()} method returns the correct line.
   */
  @Test
  void getLine() {
    assertEquals("RE30", trainDeparture.getLine(), "GetLine: Returns the correct line.");
  }

  /**
   * Positive test to check if the {@link TrainDeparture#setLine(String)} method sets the line.
   */
  @Test
  void positiveSetLine() {
    trainDeparture.setLine("RE20");
    assertEquals("RE20", trainDeparture.getLine(), "Positive setLine: Line set.");
  }

  /**
   * Negative test to check if the {@link TrainDeparture#setLine(String)} method sets the line.
   */
  @Test
  void negativeSetLine() {
    trainDeparture.setLine("RE20");
    assertNotEquals("RE30", trainDeparture.getLine(), "Negative setLine: Line not set correctly.");
  }

  /**
   * Checks if the {@link TrainDeparture#getTrainNumber()} method returns the correct train number.
   */
  @Test
  void getTrainNumber() {
    assertEquals(61, trainDeparture.getTrainNumber(), "GetTrainNumber: Returns the correct train number.");
  }

  /**
   * Positive test to check if the {@link TrainDeparture#setTrainNumber(int)} method sets the train number.
   */
  @Test
  void positiveSetTrainNumber() {
    trainDeparture.setTrainNumber(63);
    assertEquals(63, trainDeparture.getTrainNumber(), "Positive setTrainNumber: Train number set.");
  }

  /**
   * Negative test to check if the {@link TrainDeparture#setTrainNumber(int)} method sets the train number.
   */
  @Test
  void negativeSetTrainNumber() {
    trainDeparture.setTrainNumber(63);
    assertNotEquals(61, trainDeparture.getTrainNumber(), "Negative setTrainNumber: Train number not set correctly.");
  }

  /**
   * Checks if the {@link TrainDeparture#getDestination()} method returns the correct destination.
   */
  @Test
  void getDestination() {
    assertEquals("Destination", trainDeparture.getDestination(), "GetDestination: Returns the correct destination.");
  }

  /**
   * Positive test to check if the {@link TrainDeparture#setDestination(String)} method sets the destination.
   */
  @Test
  void positiveSetDestination() {
    trainDeparture.setDestination("Oslo");
    assertEquals("Oslo", trainDeparture.getDestination(), "Positive setDestination: Destination set.");
  }

  /**
   * Negative test to check if the {@link TrainDeparture#setDestination(String)} method sets the destination.
   */
  @Test
  void negativeSetDestination() {
    trainDeparture.setDestination("Oslo");
    assertNotEquals("Bergen", trainDeparture.getDestination(), "Negative setDestination: Destination not set correctly.");
  }

  /**
   * Checks if the {@link TrainDeparture#getDepartureTime()} method returns the correct departure time.
   */
  @Test
  void getDepartureTime() {
    assertEquals(LocalTime.of(8, 0), trainDeparture.getDepartureTime(), "GetDepartureTime: Returns the correct departure time.");
  }

  /**
   * Positive test to check if the {@link TrainDeparture#setDepartureTime(LocalTime)} method sets the departure time.
   */
  @Test
  void positiveSetDepartureTime() {
    LocalTime departureTime = LocalTime.of(9, 0);
    trainDeparture.setDepartureTime(departureTime);
    assertEquals(departureTime, trainDeparture.getDepartureTime(), "Positive setDepartureTime: Departure time set.");
  }

  /**
   * Negative test to check if the {@link TrainDeparture#setDepartureTime(LocalTime)} method sets the departure time.
   */
  @Test
  void negativeSetDepartureTime() {
    LocalTime departureTime = LocalTime.of(9, 0);
    trainDeparture.setDepartureTime(departureTime);
    assertNotEquals(LocalTime.of(8, 0), trainDeparture.getDepartureTime(), "Negative setDepartureTime: Departure time not set correctly.");
  }

  /**
   * Checks if the {@link TrainDeparture#getDelay()} method returns the correct delay.
   */
  @Test
  void getDelay() {
    assertEquals(LocalTime.parse("00:00"), trainDeparture.getDelay(), "GetDelay: Returns the correct delay.");
  }

  /**
   * Positive test to check if the {@link TrainDeparture#setDelay(LocalTime)} method sets the delay.
   */
  @Test
  void positiveSetDelay() {
    LocalTime delay = LocalTime.of(0, 30);
    trainDeparture.setDelay(delay);
    assertEquals(LocalTime.of(0, 30), trainDeparture.getDelay(), "Positive setDelay: Delay set.");
  }

  /**
   * Negative test to check if the {@link TrainDeparture#setDelay(LocalTime)} method sets the delay.
   */
  @Test
  void negativeSetDelay() {
    LocalTime delay = LocalTime.of(0, 30);
    trainDeparture.setDelay(delay);
    assertNotEquals(LocalTime.parse("00:00"), trainDeparture.getDelay(), "Negative setDelay: Delay not set correctly.");
  }

  /**
   * Checks if the {@link TrainDeparture#getLatestTime()} method returns the correct latest time.
   * The latest time is either the original departure time or the original departure time plus the delay.
   */
  @Test
  void getLatestTime() {
    LocalTime departureTime = LocalTime.of(9, 0);
    trainDeparture.setDepartureTime(departureTime);
    LocalTime delay = LocalTime.of(1, 0);
    trainDeparture.setDelay(delay);
    assertEquals(LocalTime.of(10, 0), trainDeparture.getLatestTime(), "GetLatestTime: Returns the correct latest time.");




  }
}