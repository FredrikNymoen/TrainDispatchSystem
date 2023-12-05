package edu.ntnu.stud.inputhandler;

import edu.ntnu.stud.inputvalidator.InputValidator;
import edu.ntnu.stud.printer.Printer;
import edu.ntnu.stud.station.Station;
import edu.ntnu.stud.traindeparture.TrainDeparture;
import edu.ntnu.stud.utility.MenuOptions; //import the enum with the numbers for the menu
import edu.ntnu.stud.utility.TrainOptions; //import the enum TrainOptions
import edu.ntnu.stud.utility.TypeOfTime; //import the enum TypeOfTime
import edu.ntnu.stud.utility.ValidationResponses; //import the enum ValidationResponses
import java.time.LocalTime;
import java.util.Iterator;
import java.util.Scanner;

/**
 * This class is responsible for reading user inputs. It calls the methods from other objects to
 * validate user input, print messages and perform actions. It also contains the main loop of the
 * application.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 * @see InputValidator
 * @see Printer
 * @see Station
 */
public class InputHandler {

  private final Scanner inputReader; //Scanner for reading user input
  private final InputValidator validator; //InputValidator for validating user input
  private final Printer printer; //Printer for printing messages
  private Station station; //Station for storing train departures
  private String choice = "";

  /**
   * This constructor initializes objects from the Scanner, Station, InputValidator and Printer
   * classes.
   */
  public InputHandler() {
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
   * Returns the menu option based on the user input.
   *
   * @param choice the user input
   * @return the menu option
   */
  public MenuOptions getMenuOptionByInput(String choice) {
    MenuOptions menuOption = MenuOptions.INVALID_INPUT; //sets the default option to invalid input
    for (MenuOptions option : MenuOptions.values()) { //loops through all the options
      if (option.getNumber().equals(choice)) { //if the user input matches the option number
        menuOption = option; //set the menu option to the option
      }
    }
    return menuOption;
  }

  /**
   * Presents the menu for the user, and awaits input from the user. The user has 8 different
   * options from the menu.
   */
  public void menu() {
    while (!choice.equals(MenuOptions.QUIT.getNumber())) {
      printMenu(); //print menu
      choice = inputReader.nextLine();

      switch (getMenuOptionByInput(choice)) {
        case SHOW_DEPARTURES -> isEmptyDepartures(
            TrainOptions.GET_DEPARTURES); //checks if hashmap is empty, if not: print all departures
        case SET_DEPARTURE -> setDeparture(); //set a new departure
        case SET_TRACK -> isEmptyDepartures(
            TrainOptions.SET_TRACK); //If the train list isn't empty, set a track for a train
        case SET_DELAY -> isEmptyDepartures(
            TrainOptions.SET_DELAY); //If the train list isn't empty, set a delay for a train
        case SEARCH_TRAIN_BY_NUMBER -> isEmptyDepartures(
            TrainOptions.SEARCH_FOR_TRAIN_BY_NUMBER); //if a train exists, search by number
        case SEARCH_TRAIN_BY_DESTINATION -> isEmptyDepartures(
            TrainOptions.SEARCH_FOR_TRAIN_BY_DESTINATION);  //list not empty, search by destination
        case UPDATE_TIME -> updateTime(); //update the time
        case QUIT -> quit(); //quit the application
        default -> printer.printWrongNumber(); //if user writes something that isn't on the menu
      }
    }
  }

  /**
   * Makes the user write a train number, destination, line and departure time. Then it makes a
   * train-departure object with a method in station, and adds it to the hashmap. At last, it calls
   * the method that prints the train-departure.
   */
  public void setDeparture() {
    printer.printSeparator();
    int trainNumber = askForTrainNumber(
        true); //true because we want an error message if the train number exist
    station.setDeparture(trainNumber, askForDestination(), askForLine(),
        askForTime(TypeOfTime.DEPARTURE_TIME));
    showDeparture(trainNumber);
  }

  /**
   * Makes the user write a train number until it is valid.
   *
   * @param makingNewTrainDeparture If true, method prints error if train exists
   * @return the train number as an integer
   */
  public int askForTrainNumber(boolean makingNewTrainDeparture) {
    boolean flag = false;
    String trainNumber = "";
    do {
      printer.printWriteTrainNumber();
      trainNumber = inputReader.nextLine();
      switch (validator.readValidTrainNumber(trainNumber, station, makingNewTrainDeparture)) {
        case VALID -> flag = true;
        case TRAIN_NUMBER_EXIST ->
            printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_EXIST);
        default -> printer.printErrorMessage(ValidationResponses.INVALID_TRAIN_NUMBER);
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
        default -> printer.printErrorMessage(ValidationResponses.INVALID_DESTINATION);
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
        default -> printer.printErrorMessage(ValidationResponses.INVALID_LINE);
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
      printer.printWriteTime(typeOfTime.getTypeTime());
      time = inputReader.nextLine();
      switch (validator.readValidLocalTime(time, station.getTime(), typeOfTime)) {
        case VALID -> flag = true;
        case TIME_BEFORE_CURRENT_TIME ->
            printer.printErrorMessage(ValidationResponses.TIME_BEFORE_CURRENT_TIME);
        default -> printer.printErrorMessage(ValidationResponses.INVALID_TIME_FORMAT);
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
      if (validator.readValidTrack(track) == ValidationResponses.VALID) {
        flag = true;
      } else {
        printer.printErrorMessage(ValidationResponses.INVALID_TRACK_NUMBER);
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
    printer.printSmallSeparator();
    printer.printHeader();
    station.getSortedDepartures().forEachRemaining(printer::printTrainDeparture);
    if (onlyShowsDepartures) {
      printer.printSeparator();
    }
  }

  /**
   * Makes the user write a train number until it is valid. Then it makes the user write a track
   * number until it is valid. Then it calls the method that sets the track for the train.
   */
  public void setTrack() {
    getDepartures(
        false); //false, because we don't want a separator after the train departures
    printer.printSetTrack();
    int trainNumber = askForTrainNumber(false);
    if (station.checkIfTrainNumberExist(trainNumber)) {
      int track = askForTrackNumber();
      station.setTrackForTrain(trainNumber, track);
      printer.printHeader();
      printer.printTrainDeparture(station.getTrainDeparture(trainNumber));
      printer.printSeparator();
    } else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SET_TRACK);
    }

  }

  /**
   * Asks the user if they want to return to the menu. If the user writes "y", it returns to the
   * menu. If the user writes "n", it stays in the option the user asked for.
   *
   * @param trainOption option that the user chose from the menu (set track, set delay, search for
   *                    train by number or search for train by destination)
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
   * Makes the user write a train number until it is valid. Then it makes the user write a delay
   * until it is valid. Then it calls the method that sets the delay for the train.
   */
  public void addDelay() {
    getDepartures(
        false); //false, because we don't want a separator after the train departures
    printer.printSetDelay();
    int trainNumber = askForTrainNumber(
        false); //false because we don't want an error message if the train number exist

    if (station.checkIfTrainNumberExist(trainNumber)) {
      LocalTime delay = askForTime(TypeOfTime.DELAY);
      if (validator.readValidDelay(station.getTrainDeparture(trainNumber).getLatestTime(),
          delay) == ValidationResponses.VALID) { //valid
        station.setDelayForTrain(trainNumber, delay);
        showDeparture(trainNumber);
      } else { //delays train past midnight
        printer.printErrorMessage(ValidationResponses.DELAY_TOO_LONG);
        askForNewSearch(TrainOptions.SET_DELAY);
      }
    } else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SET_DELAY);
    }
  }

  /**
   * Updates the time. Calls the method that removes all the train departures that have left the
   * station.
   */
  public void updateTime() {
    printer.printSeparator();
    printer.printUpdateTheTime(station.getTime());
    LocalTime time = askForTime(TypeOfTime.NEW_TIME);
    if (!time.equals(station.getTime())) {
      station.setTime(time);
      printer.printNewTime(station.getTime());
    }
    printer.printSeparator();
  }


  /**
   * Makes the user write a train number until it is valid. Then it calls the method that prints the
   * train departure based on train number
   */
  public void searchForTrainByNumber() {
    getDepartures(
        false); //false, because we don't want a separator after the train departures
    printer.printSearchForTrainByNumber();
    int trainNumber = askForTrainNumber(
        false); //false because we don't want an error message if the train number exist

    if (station.checkIfTrainNumberExist(trainNumber)) {
      if (station.checkIfTrainHasDeparted(trainNumber)) {
        printer.trainHasDeparted(station.getTrainDeparture(trainNumber));
        printer.printSeparator();
      } else {
        showDeparture(trainNumber);
      }
    } else {
      printer.printErrorMessage(ValidationResponses.TRAIN_NUMBER_NOT_EXIST);
      askForNewSearch(TrainOptions.SEARCH_FOR_TRAIN_BY_NUMBER);
    }
  }

  /**
   * Makes the user write a destination until it is valid. Then it calls the method that prints all
   * the train departures that have the same destination as the one the user wrote.
   */
  public void searchForTrainByDestination() {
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
   * Checks if the train list is empty. If it isn't empty, it calls the method that the user chose
   * from the menu. If it is empty, it prints an error message.
   *
   * @param function the method that the user chose from the menu
   */
  public void isEmptyDepartures(TrainOptions function) {
    if (station.getSortedDepartures().hasNext()) {
      switch (function) {
        case SET_TRACK -> setTrack();
        case SET_DELAY -> addDelay();
        case SEARCH_FOR_TRAIN_BY_NUMBER -> searchForTrainByNumber();
        case SEARCH_FOR_TRAIN_BY_DESTINATION -> searchForTrainByDestination();
        default -> // (case GET_DEPARTURES)
            getDepartures(true); //true because we only want to show the departures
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
    station.setDeparture(74, "Oslo", "L32", LocalTime.parse("15:15"));
    station.setDeparture(78, "Drammen", "RE33", LocalTime.parse("17:30"));
  }

  /**
   * Prints a goodbye message.
   */
  public void quit() {
    printer.printGoodbye();
  }
}