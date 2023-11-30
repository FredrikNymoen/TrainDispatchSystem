package edu.ntnu.stud.trainDeparture;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalTime;

class TrainDepartureTest {
  private TrainDeparture trainDeparture;

  @BeforeEach
  void setUp() {
    trainDeparture = new TrainDeparture("RE30", 61, "Destination", LocalTime.of(8, 0));
  }

  @Test
  void getTrack() {
    assertEquals(-1, trainDeparture.getTrack());
  }

  @Test
  void positiveSetTrack() {
    trainDeparture.setTrack(4);
    assertEquals(4, trainDeparture.getTrack());
  }

  @Test
  void negativeSetTrack() {
    trainDeparture.setTrack(4);
    assertNotEquals(-1, trainDeparture.getTrack());
  }

  @Test
  void getLine() {
    assertEquals("RE30", trainDeparture.getLine());
  }

  @Test
  void positiveSetLine() {
    trainDeparture.setLine("RE20");
    assertEquals("RE20", trainDeparture.getLine());
  }

  @Test
  void negativeSetLine() {
    trainDeparture.setLine("RE20");
    assertNotEquals("RE30", trainDeparture.getLine());
  }

  @Test
  void getTrainNumber() {
    assertEquals(61, trainDeparture.getTrainNumber());
  }

  @Test
  void positiveSetTrainNumber() {
    trainDeparture.setTrainNumber(63);
    assertEquals(63, trainDeparture.getTrainNumber());
  }

  @Test
  void negativeSetTrainNumber() {
    trainDeparture.setTrainNumber(63);
    assertNotEquals(61, trainDeparture.getTrainNumber());
  }

  @Test
  void getDestination() {
    assertEquals("Destination", trainDeparture.getDestination());
  }

  @Test
  void positiveSetDestination() {
    trainDeparture.setDestination("Oslo");
    assertEquals("Oslo", trainDeparture.getDestination());
  }

  @Test
  void negativeSetDestination() {
    trainDeparture.setDestination("Oslo");
    assertNotEquals("Drammen", trainDeparture.getDestination());
  }

  @Test
  void getDepartureTime() {
    assertEquals(LocalTime.of(8, 0), trainDeparture.getDepartureTime());
  }

  @Test
  void positiveSetDepartureTime() {
    LocalTime departureTime = LocalTime.of(9, 0);
    trainDeparture.setDepartureTime(departureTime);
    assertEquals(departureTime, trainDeparture.getDepartureTime());
  }

  @Test
  void negativeSetDepartureTime() {
    LocalTime departureTime = LocalTime.of(9, 0);
    trainDeparture.setDepartureTime(departureTime);
    assertNotEquals(LocalTime.of(8, 0), trainDeparture.getDepartureTime());
  }

  @Test
  void getDelay() {
    assertEquals(LocalTime.parse("00:00"), trainDeparture.getDelay());
  }

  @Test
  void positiveSetDelay() {
    LocalTime delay = LocalTime.of(0, 30);
    trainDeparture.setDelay(delay);
    assertEquals(LocalTime.of(0, 30), trainDeparture.getDelay());
  }

  @Test
  void negativeSetDelay() {
    LocalTime delay = LocalTime.of(0, 30);
    trainDeparture.setDelay(delay);
    assertNotEquals(LocalTime.parse("00:00"), trainDeparture.getDelay());
  }

  @Test
  void getLatestTime() {
    LocalTime departureTime = LocalTime.of(9, 0);
    trainDeparture.setDepartureTime(departureTime);
    LocalTime delay = LocalTime.of(1, 0);
    trainDeparture.setDelay(delay);
    assertEquals(LocalTime.of(10, 0), trainDeparture.getLatestTime());
  }
}