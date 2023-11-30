package edu.ntnu.stud.station;

import static org.junit.jupiter.api.Assertions.*;

import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.Iterator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StationTest {

  private Station station;

  @BeforeEach
  void setUp() {
    station = new Station();
    station.setDeparture(1, "Oslo", "L1", LocalTime.of(10,0));
  }

  @AfterEach
  void tearDown() {
  }

  @Test
  void positiveSetDeparture() {
    assertTrue(station.getSortedDepartures().hasNext());
  }

  @Test
  void negativeSetDeparture() {
    assertNotEquals(false, station.getSortedDepartures().hasNext());
  }

  @Test
  void getTime() {
    assertEquals(LocalTime.parse("00:00"), station.getTime());
  }

  @Test
  void positiveSetTime() {
    station.setTime(LocalTime.parse("10:00"));
    assertEquals(LocalTime.parse("10:00"), station.getTime());
  }

  @Test
  void negativeSetTime() {
    station.setTime(LocalTime.parse("10:00"));
    assertNotEquals(LocalTime.parse("00:00"), station.getTime());
  }

  @Test
  void positiveSetTrackForTrain() {
    station.setTrackForTrain(1, 1);
    assertEquals(1, station.getTrainDeparture(1).getTrack());
  }

  @Test
  void negativeSetTrackForTrain() {
    station.setTrackForTrain(1, 1);
    assertNotEquals(-1, station.getTrainDeparture(1).getTrack());
  }

  @Test
  void positiveSetDelayForTrain() {
    station.setDelayForTrain(1, LocalTime.of(0, 30));
    assertEquals(LocalTime.of(0, 30), station.getTrainDeparture(1).getDelay());
  }

  @Test
  void negativeSetDelayForTrain() {
    station.setDelayForTrain(1, LocalTime.of(0, 30));
    assertNotEquals(LocalTime.of(1,0), station.getTrainDeparture(1).getDelay());
  }

  @Test
  void getTrainDeparture() {
    station.setDeparture(2, "Trondheim", "L1", LocalTime.of(10,0));
    assertEquals("Trondheim", station.getTrainDeparture(2).getDestination());
  }

  @Test
  void searchForTrainByDestination() {
    station.setDeparture(2, "Oslo", "RE30", LocalTime.of(21,0));
    int count = 0;
    Iterator<TrainDeparture> iterator = station.searchForTrainByDestination("Oslo");
    while(iterator.hasNext()) {
      iterator.next();
      count++;
    }
    assertEquals(2, count);
  }

  @Test
  void getSortedDepartures() {
    station.setDeparture(2, "Oslo", "RE30", LocalTime.of(21,0));
    station.setDeparture(3, "Drammen", "RE10", LocalTime.of(5,0));
    Iterator<TrainDeparture> iterator = station.getSortedDepartures();
    assertEquals(3, iterator.next().getTrainNumber());
    assertEquals(1, iterator.next().getTrainNumber());
    assertEquals(2, iterator.next().getTrainNumber());
  }

  @Test
  void checkIfTrainNumberExist() {
    assertTrue(station.checkIfTrainNumberExist(1));
  }

  @Test
  void checkIfTrainHasDeparted() {
    station.setTime(LocalTime.of(20,0));
    assertTrue(station.checkIfTrainHasDeparted(1));
  }
}