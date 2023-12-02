package edu.ntnu.stud;

import edu.ntnu.stud.userinterface.UserInterface;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {

  private UserInterface userInterface;

  public void init() {
    userInterface = new UserInterface();
  }

  public void start() {
    userInterface.printWelcome();
    userInterface.makeInitialDepartures();
    userInterface.menu();
  }

  public static void main(String[] args) {
    TrainDispatchApp trainDispatchApp = new TrainDispatchApp();
    trainDispatchApp.init();
    trainDispatchApp.start();
  }
}