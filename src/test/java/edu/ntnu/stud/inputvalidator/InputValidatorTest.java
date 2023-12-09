package edu.ntnu.stud.inputvalidator;

import static org.junit.jupiter.api.Assertions.*;

import edu.ntnu.stud.utility.TypeOfTime;
import edu.ntnu.stud.utility.ValidationResponses;
import edu.ntnu.stud.station.Station;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for the {@link InputValidator} class.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 */
class InputValidatorTest {

  private InputValidator inputValidator;

  /**
   * Initializes the {@link InputValidator} object before every test case method.
   */
  @BeforeEach
  void setUp() {
    inputValidator = new InputValidator();
  }

  /**
   * Checks if the {@link InputValidator#readValidTrack(String)} method returns the correct response depending on the track input.
   */
  @Test
  void readValidTrack() {
    assertEquals(ValidationResponses.VALID, inputValidator.readValidTrack("1"), "Valid track number."); //valid
    assertEquals(ValidationResponses.INVALID_TRACK_NUMBER, inputValidator.readValidTrack("0"), "Invalid track number: out of range."); //invalid because it isn't between 1 and 100
    assertEquals(ValidationResponses.INVALID_TRACK_NUMBER, inputValidator.readValidTrack("hello"), "Invalid track number: not a number."); //invalid because it isn't a number
  }

  /**
   * Checks if the {@link InputValidator#readValidLocalTime(String, LocalTime, TypeOfTime)} method returns the correct response depending on the time input.
   */
  @Test
  void readValidLocalTime() {
    LocalTime currentTime = LocalTime.of(8,0);
    assertEquals(ValidationResponses.VALID, inputValidator.readValidLocalTime("10:00", currentTime, TypeOfTime.DEPARTURE_TIME), "Valid time."); //valid because it sets departure time after current time on the right format "hh:mm"
    assertEquals(ValidationResponses.INVALID_TIME_FORMAT, inputValidator.readValidLocalTime("hello", currentTime, TypeOfTime.NEW_TIME), "Invalid time format: not on the format hh:mm."); //invalid because it isn't on the right format "hh:mm"
    assertEquals(ValidationResponses.INVALID_TIME_FORMAT, inputValidator.readValidLocalTime("12:00:00", currentTime, TypeOfTime.DEPARTURE_TIME), "Invalid time format: on the format hh:mm:ss."); //invalid because it sets departure time on the wrong format "hh:mm:ss"
    assertEquals(ValidationResponses.TIME_BEFORE_CURRENT_TIME, inputValidator.readValidLocalTime("06:00", currentTime, TypeOfTime.NEW_TIME), "Invalid time: sets time before current time."); //invalid because it sets new time before current time
    assertEquals(ValidationResponses.VALID, inputValidator.readValidLocalTime("03:00", currentTime, TypeOfTime.DELAY), "Valid delay time."); //valid because the delay is on the right format "hh:mm"
  }

  /**
   * Checks if the {@link InputValidator#readValidDelay(LocalTime, LocalTime)} method returns the correct response depending on the delay input.
   */
  @Test
  void readValidDelay() {
    LocalTime departureTimeToTrain = LocalTime.of(8,0);
    assertEquals(ValidationResponses.VALID, inputValidator.readValidDelay(departureTimeToTrain, LocalTime.of(0, 30)), "Valid delay: before midnight."); //valid because the delay is before midnight
    assertEquals(ValidationResponses.DELAY_TOO_LONG, inputValidator.readValidDelay(departureTimeToTrain, LocalTime.of(20, 0)), "Invalid delay: after midnight."); //invalid because the delay is after midnight
  }

  /**
   * Checks if the {@link InputValidator#readValidTrainNumber(String, Station,boolean)} method returns the correct response depending on the train number input.
   */
  @Test
  void readValidTrainNumber() {
    Station station = new Station();
    station.setDeparture(1, "Oslo", "L1", LocalTime.of(10,0));
    assertEquals(ValidationResponses.VALID, inputValidator.readValidTrainNumber("1", station, false), "Valid train number: not adding a new train."); //valid because the user is not adding a new train
    assertEquals(ValidationResponses.TRAIN_NUMBER_EXIST, inputValidator.readValidTrainNumber("1", station, true), "Invalid train number: adding a new train and the train number already exists."); //invalid because the user is adding a new train and the train number already exist
    assertEquals(ValidationResponses.INVALID_TRAIN_NUMBER, inputValidator.readValidTrainNumber("0", station, false), "Invalid train number: out of range."); //invalid because the train number isn't between 1 and 1000
    assertEquals(ValidationResponses.INVALID_TRAIN_NUMBER, inputValidator.readValidTrainNumber("hello", station, false), "Invalid train number: not a number."); //invalid because the train number isn't a number
  }

  /**
   * Checks if the {@link InputValidator#readValidLine(String)} method returns the correct response depending on the line input.
   */
  @Test
  void readValidLine() {
    assertEquals(ValidationResponses.VALID, inputValidator.readValidLine("L1"), "Valid line."); //valid
    assertEquals(ValidationResponses.EMPTY_LINE, inputValidator.readValidLine(" "), "Invalid line: empty line."); //invalid because the line has no letters or numbers
    assertEquals(ValidationResponses.TOO_MANY_CHARACTERS_IN_LINE, inputValidator.readValidLine("L12345"),"Invalid line: too many characters."); //invalid because the line is more than 4 characters
    assertEquals(ValidationResponses.INVALID_LINE, inputValidator.readValidLine("L!"),"Invalid line: contains special characters."); //invalid because the line contains special characters
  }

  /**
   * Checks if the {@link InputValidator#readValidDestination(String)} method returns the correct response depending on the destination input.
   */
  @Test
  void readValidDestination() {
    assertEquals(ValidationResponses.VALID, inputValidator.readValidDestination("Oslo"), "Valid destination: only contains letters."); //valid because the destination only contains letters
    assertEquals(ValidationResponses.DESTINATION_MORE_THAN_15_CHARACTERS, inputValidator.readValidDestination("OsloOsloOsloOsloOsloOsloOslo"), "Valid destination: will be shortened to 15 characters."); //valid, but will be shortened because the destination is more than 15 characters
    assertEquals(ValidationResponses.EMPTY_DESTINATION, inputValidator.readValidDestination(" "), "Invalid destination: no letters."); //invalid because the destination has no letters
    assertEquals(ValidationResponses.INVALID_DESTINATION, inputValidator.readValidDestination("Oslo123"),"Invalid destination: contains numbers."); //invalid because the destination contains numbers
  }
}