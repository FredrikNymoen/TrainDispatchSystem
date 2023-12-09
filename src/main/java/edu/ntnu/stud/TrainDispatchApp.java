package edu.ntnu.stud;

import edu.ntnu.stud.userinterface.InputHandler;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {

  private InputHandler inputHandler;

  public void init() {
    inputHandler = new InputHandler();
  }

  public void start() {
    inputHandler.printWelcome();
    inputHandler.makeInitialDepartures();
    inputHandler.menu();
  }

  public static void main(String[] args) {
    TrainDispatchApp trainDispatchApp = new TrainDispatchApp();
    trainDispatchApp.init();
    trainDispatchApp.start();
  }
}