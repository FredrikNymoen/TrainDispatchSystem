package edu.ntnu.stud.utility;

/**
 * This enum contains the options for the user that relies on that the train-departure hashMap isn't
 * empty.
 *
 * @author Fredrik Nymoen
 * @version v1.0.0
 */
public enum TrainOptions {
  GET_DEPARTURES, //shows all the train departures
  SET_TRACK, //sets the track for a train departure
  SET_DELAY, //sets the delay for a train departure
  SEARCH_FOR_TRAIN_BY_NUMBER, //searches for a train departure by train number
  SEARCH_FOR_TRAIN_BY_DESTINATION //searches for a train departure by destination
}

