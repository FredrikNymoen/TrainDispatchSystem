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
  void setTrack() {
    trainDeparture.setTrack(4);
    assertEquals(4, trainDeparture.getTrack());
  }

  @Test
  void getLine() {
    assertEquals("RE30", trainDeparture.getLine());
  }

  @Test
  void setLine() {
    trainDeparture.setLine("RE20");
    assertEquals("RE20", trainDeparture.getLine());
  }

  @Test
  void getTrainNumber() {
    assertEquals(61, trainDeparture.getTrainNumber());
  }

  @Test
  void setTrainNumber() {
    trainDeparture.setTrainNumber(63);
    assertEquals(63, trainDeparture.getTrainNumber());
  }

  @Test
  void getDestination() {
    assertEquals("Destination", trainDeparture.getDestination());
  }

  @Test
  void setDestination() {
    trainDeparture.setDestination("NewDestination");
    assertEquals("NewDestination", trainDeparture.getDestination());
  }

  @Test
  void getDepartureTime() {
    assertEquals(LocalTime.of(8, 0), trainDeparture.getDepartureTime());
  }

  @Test
  void setDepartureTime() {
    LocalTime newTime = LocalTime.of(9, 0);
    trainDeparture.setDepartureTime(newTime);
    assertEquals(newTime, trainDeparture.getDepartureTime());
  }

  @Test
  void getDelay() {
    assertEquals(LocalTime.parse("00:00"), trainDeparture.getDelay());
  }

  @Test
  void setDelay() {
    LocalTime delay = LocalTime.of(0, 30);
    trainDeparture.setDelay(delay);
    assertEquals(LocalTime.of(0, 30), trainDeparture.getDelay());
  }
}