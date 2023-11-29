package edu.ntnu.stud.userInterface;

import edu.ntnu.stud.utility.TrainOptions; //import the enum TrainOptions
import edu.ntnu.stud.utility.MenuOptions; //import the class Utility with static variables
import edu.ntnu.stud.utility.ValidationResponses; //import the enum ValidationResponses
import edu.ntnu.stud.utility.TypeOfTime; //import the enum TypeOfTime
import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.trainDeparture.TrainDeparture;
import edu.ntnu.stud.inputValidator.InputValidator;
import edu.ntnu.stud.printer.Printer;
import java.time.LocalTime;
import java.util.Iterator;
import java.util.Scanner;


/**
 * This class represents the user interface for the train dispatch application. It calls the methods
 * from other objects to validate user input, print messages and perform actions. It also contains
 * the main loop of the application.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 * @see InputValidator
 * @see Printer
 * @see Station
 */
public class UserInterface {
  private final Scanner inputReader; //Scanner for reading user input
  private final InputValidator validator; //InputValidator for validating user input
  private final Printer printer; //Printer for printing messages
  private Station station; //Station for storing train departures
  private String choice = "";

  /**
   * Constructor for objects of class UserInterface. It initializes the Scanner, Station,
   * InputValidator and Printer.
   */
  public UserInterface() {
    inputReader = new Scanner(System.in);
    station = new Station();
    validator = new InputValidator();
    printer = new Printer();
  }

  /**
   * Calls the method that prints the welcome message.
   */
  public void printWelcome() {
    printer.printWelcome();
  }

  /**
   * Calls the method that prints the menu.
   */
  public void printMenu() {
    printer.printMenu(station.getTime());
  }

  /**
   * Presents the menu for the user, and awaits input from the user.
   * The user has 8 different options from the menu.
   */
  public void menu() {
    while (!choice.equals(MenuOptions.QUIT)) {
      printMenu(); //print menu
      choice = inputReader.nextLine();

      switch (choice) {
        case MenuOptions.SHOW_DEPARTURES -> isEmptyDepartures(
            TrainOptions.GET_DEPARTURES); //If the train list isn't empty, show all the departures sorted by departure time
        case MenuOptions.SET_DEPARTURE -> setDeparture(); //set a new departure
        case MenuOptions.SET_TRACK -> isEmptyDepartures(
            TrainOptions.SET_TRACK); //If the train list isn't empty, set a track for a train
        case MenuOptions.SET_DELAY -> isEmptyDepartures(
            TrainOptions.SET_DELAY); //If the train list isn't empty, set a delay for a train
        case MenuOptions.SEARCH_TRAIN_BY_NUMBER -> isEmptyDepartures(
            TrainOptions.SEARCH_FOR_TRAIN_BY_NUMBER); //If the train list isn't empty, search for a train by train number
        case MenuOptions.SEARCH_TRAIN_BY_DESTINATION -> isEmptyDepartures(
            TrainOptions.SEARCH_FOR_TRAIN_BY_DESTINATION); //If the train list isn't empty, search for a train by destination
        case MenuOptions.UPDATE_TIME -> updateTime(); //update the time
        case MenuOptions.QUIT -> quit(); //quit the application
        default ->
            printer.printWrongNumber(); //if the user types a number that isn't in the menu, print an error message
      }
    }
  }

  /**
   * Makes the user write a train number, destination, line and departure time.
   * Then it makes a traindeparture object with a method in station, and adds it to the hashmap.
   * At last, it calls the method that prints the traindeparture.
   */
  public void setDeparture() {
    printer.printSeparator();
    int trainNumber = askForTrainNumber(true);
    station.setDeparture(trainNumber, askForDestination(), askForLine(),
        askForTime(TypeOfTime.DEPARTURE_TIME));
    showDeparture(trainNumber);
  }

  /**
   * Makes the user write a train number until it is valid.
   *
   * @param invalidIfNumberExist if true, the method will print an error message if the train number already exists
   * @return the train number as an integer
   */
  public int askForTrainNumber(boolean invalidIfNumberExist) {
    boolean flag = false;
    String trainNumber = "";
    do {
      printer.printWriteTrainNumber();
      trainNumber = inputReader.nextLine();
      switch (validator.readValidTrainNumber(trainNumber, station, invalidIfNumberExist)) {
        case VALID -> flag = true;
        case TRAIN_NUMBER_EXIST ->
            printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_EXIST);
        case TRAIN_NUMBER_NOT_VALID_NUMBER ->
            printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_VALID_NUMBER);
      }
    } while (!flag);
    return Integer.parseInt(trainNumber);
  }

  /**
   * Makes the user write a destination until it is valid.
   *
   * @return the destination as a string
   */
  public String askForDestination() {
    boolean flag = false;
    String destination = "";
    do {
      printer.printWriteDestination();
      destination = inputReader.nextLine();
      switch (validator.readValidDestination(destination)) {
        case VALID -> flag = true;
        case DESTINATION_MORE_THAN_15_CHARACTERS -> {
          destination = destination.substring(0, 15) + ".";
          flag = true;
        }
        case EMPTY_DESTINATION -> printer.printErrorMessage(ValidationResponses.EMPTY_DESTINATION);
        case WRONG_DESTINATION -> printer.printErrorMessage(ValidationResponses.WRONG_DESTINATION);
      }
    } while (!flag);
    return destination.substring(0, 1).toUpperCase()
        + destination.substring(1).toLowerCase();
  }

  /**
   * Makes the user write a line until it is valid.
   *
   * @return the line as a string
   */
  public String askForLine() {
    boolean flag = false;
    String line = "";
    do {
      printer.printWriteLine();
      line = inputReader.nextLine();
      switch (validator.readValidLine(line)) {
        case VALID -> flag = true;
        case EMPTY_LINE -> printer.printErrorMessage(ValidationResponses.EMPTY_LINE);
        case TOO_MANY_CHARACTERS_IN_LINE ->
            printer.printErrorMessage(ValidationResponses.TOO_MANY_CHARACTERS_IN_LINE);
        case WRONG_LINE -> printer.printErrorMessage(ValidationResponses.WRONG_LINE);
      }
    } while (!flag);
    return line;
  }

  /**
   * Makes the user write a time until it is valid.
   *
   * @param typeOfTime the type of time that is asked for (departure time, delay or new time)
   * @return the time as a LocalTime object
   */
  public LocalTime askForTime(TypeOfTime typeOfTime) {
    boolean flag = false;
    String time = "";
    do {
      printer.printWriteTime(typeOfTime.getTypeOfTime());
      time = inputReader.nextLine();
      switch (validator.readValidLocalTime(time, station.getTime(), typeOfTime)) {
        case VALID -> flag = true;
        case TIME_BEFORE_CURRENT_TIME ->
            printer.printErrorMessage(ValidationResponses.TIME_BEFORE_CURRENT_TIME);
        case WRONG_TIME_FORMAT -> printer.printErrorMessage(ValidationResponses.WRONG_TIME_FORMAT);
      }
    } while (!flag);
    return LocalTime.parse(time);
  }

  /**
   * Makes the user write a track number until it is valid.
   *
   * @return the track number as an integer
   */
  public int askForTrackNumber() {
    boolean flag = false;
    String track = "";
    do {
      printer.printWriteTrack();
      track = inputReader.nextLine();
      switch (validator.readValidTrack(track)) {
        case VALID -> flag = true;
        case WRONG_TRACK_NUMBER ->
            printer.printErrorMessage(ValidationResponses.WRONG_TRACK_NUMBER);
      }
    } while (!flag);
    return Integer.parseInt(track);
  }

  /**
   * Prints a train departure based on train number.
   *
   * @param trainNumber the train number of the train departure that is to be printed
   */
  public void showDeparture(int trainNumber) {
    printer.printHeader();
    printer.printTrainDeparture(station.getTrainDeparture(trainNumber));
    printer.printSeparator();
  }

  /**
   * Prints all the train departures that haven't left the station yet, sorted by departure time.
   */
  public void getDepartures(boolean onlyShowsDepartures) {
    printer.printHeader();
    station.getSortedDepartures().forEachRemaining(printer::printTrainDeparture);
    if (onlyShowsDepartures) {
      printer.printSeparator();
    }
  }

  /**
   * Makes the user write a train number until it is valid.
   * Then it makes the user write a track number until it is valid.
   * Then it calls the method that sets the track for the train.
   */
  public void setTrack() {
    printer.printSmallSeparator();
    getDepartures(false); //false because we don't only want to show the departures. We also want to set a track.
    printer.printSetTrack();
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)) {
      int track = askForTrackNumber();
      station.setTrack(trainNumber, track);
      printer.printHeader();
      printer.printTrainDeparture(station.getTrainDeparture(trainNumber));
      printer.printSeparator();
    } else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SET_TRACK);
    }

  }

  /**
   * Asks the user if they want to return to the menu.
   * If the user writes "y", it returns to the menu.
   * If the user writes "n", it stays in the option the user asked for.
   *
   * @param trainOption option that the user chose from the menu (set track, set delay, search for train by number or search for train by destination)
   */
  public void askForNewSearch(TrainOptions trainOption) {
    boolean flag = false;
    do {
      printer.printBackToMenuQuestion();
      switch (inputReader.nextLine()) {
        case "y" -> {
          flag = true;
          printer.printSeparator();
        }
        case "n" -> {
          flag = true;
          isEmptyDepartures(trainOption);
        }
        default -> printer.printYesOrNo();
      }
    } while (!flag);
  }

  /**
   * Makes the user write a train number until it is valid.
   * Then it makes the user write a delay until it is valid.
   * Then it calls the method that sets the delay for the train.
   */
  public void addDelay() {
    printer.printSmallSeparator();
    getDepartures(false); //false because we don't only want to show the departures. We also want to add delay.
    printer.printSetDelay();
    int trainNumber = askForTrainNumber(false); //false because we don't want an error message if the train number exist

    if (checkIfTrainNumberExist(trainNumber)) {
      LocalTime delay = askForTime(TypeOfTime.DELAY);
      switch (validator.readValidDelay(station.getTrainDeparture(trainNumber).getLatestTime(), delay)) {
        case VALID -> {
          station.setDelay(trainNumber, delay);
          showDeparture(trainNumber);
        }
        case DELAY_TOO_LONG -> {
          printer.printErrorMessage(ValidationResponses.DELAY_TOO_LONG);
          askForNewSearch(TrainOptions.SET_DELAY);
        }
      }
    } else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SET_DELAY);
    }
  }

  /**
   * Updates the time.
   * Calls the method that removes all the train departures that have left the station.
   */
  public void updateTime() {
    printer.printSeparator();
    printer.printCurrentTime(station.getTime());
    LocalTime time = askForTime(TypeOfTime.NEW_TIME);
    station.setTime(time);
    removePreviousDepartures();
    printer.printSeparator();
  }

  /**
   * Removes all the train departures that have left the station.
   */
  public void removePreviousDepartures() {
    printer.printDepartedTrains();
    printer.printHeader();
    station.getSortedDepartures().forEachRemaining(trainDeparture -> {
      if (trainDeparture.getLatestTime().isBefore(station.getTime())) {
        printer.printTrainDeparture(trainDeparture);
        station.removeTrain(trainDeparture.getTrainNumber());
      }
    });
  }

  /**
   * Makes the user write a train number until it is valid.
   * Then it calls the method that prints the train departure based on train number
   */
  public void searchForTrainByNumber() {
    printer.printSmallSeparator();
    getDepartures(false);
    printer.printSearchForTrainByNumber();
    int trainNumber = askForTrainNumber(false);
    if (checkIfTrainNumberExist(trainNumber)) {
      showDeparture(trainNumber);
    } else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SEARCH_FOR_TRAIN_BY_NUMBER);
    }
  }

  /**
   * Checks if the train number exists in the hashmap.
   *
   * @param trainNumber the train number that is to be checked
   * @return true if the train number exists, false if it doesn't
   */
  public boolean checkIfTrainNumberExist(int trainNumber) {
    return station.checkIfTrainNumberExist(trainNumber);
  }

  /**
   * Makes the user write a destination until it is valid.
   * Then it calls the method that prints all the train departures that have the same destination as the one the user wrote.
   */
  public void searchForTrainByDestination() {
    printer.printSmallSeparator();
    getDepartures(false);
    printer.printSearchForTrainByDestination();
    String destination = askForDestination();
    Iterator<TrainDeparture> destinationTrains = station.searchForTrainByDestination(destination);
    if (destinationTrains.hasNext()) {
      printer.printHeader();
      destinationTrains.forEachRemaining(printer::printTrainDeparture);
      printer.printSeparator();
    } else {
      printer.printNoTrainsToDestination(destination);
      askForNewSearch(TrainOptions.SEARCH_FOR_TRAIN_BY_DESTINATION);
    }
  }

  /**
   * Checks if the train list is empty.
   * If it isn't empty, it calls the method that the user chose from the menu.
   * If it is empty, it prints an error message.
   *
   * @param function the method that the user chose from the menu
   */
  public void isEmptyDepartures(TrainOptions function) {
    if (station.getSortedDepartures().hasNext()) {
      switch (function) {
        case GET_DEPARTURES -> getDepartures(true); //true because we only want to show the departures
        case SET_TRACK -> setTrack();
        case SET_DELAY -> addDelay();
        case SEARCH_FOR_TRAIN_BY_NUMBER -> searchForTrainByNumber();
        case SEARCH_FOR_TRAIN_BY_DESTINATION -> searchForTrainByDestination();
      }
    } else {
      printer.printErrorMessage(ValidationResponses.NO_TRAIN_DEPARTURES);
    }
  }

  /**
   * Makes initial departures for the train hashmap.
   */
  public void makeInitialDepartures() {
    station.setDeparture(61, "Trondheim", "RE30", LocalTime.parse("10:00"));
    station.setDeparture(65, "Oslo", "RE31", LocalTime.parse("11:30"));
    station.setDeparture(71, "Bergen", "L50", LocalTime.parse("13:45"));
    station.setDeparture(74, "Stavanger", "L32", LocalTime.parse("15:15"));
    station.setDeparture(78, "Drammen", "RE33", LocalTime.parse("17:30"));
  }

  /**
   * Prints a goodbye message.
   */
  public void quit() {
    printer.printGoodbye();
  }
}