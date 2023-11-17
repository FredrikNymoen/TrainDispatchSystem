package edu.ntnu.stud;

import edu.ntnu.stud.utility.TrainOptions;
import edu.ntnu.stud.utility.Utility;
import edu.ntnu.stud.userInputHandler.UserInputHandler;
import java.util.Scanner;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {
  private UserInputHandler userInputHandler;
  private Scanner inputReader;
  private String choice="";


  public void init(){
    userInputHandler = new UserInputHandler();
    inputReader = new Scanner(System.in);

  }
  public void start(){
    userInputHandler.printWelcome();
    userInputHandler.makeInitialDepartures();

    while (!choice.equals(Utility.QUIT)){
      userInputHandler.menu();
      choice=inputReader.nextLine();

      switch (choice){
        case Utility.SHOW_DEPARTURES ->
            userInputHandler.isEmptyDepartures(TrainOptions.GET_DEPARTURES);
        case Utility.SET_DEPARTURE ->
            userInputHandler.setDeparture();
        case Utility.SET_TRACK ->
            userInputHandler.isEmptyDepartures(TrainOptions.SET_TRACK);
        case Utility.SET_DELAY ->
            userInputHandler.isEmptyDepartures(TrainOptions.SET_DELAY);
        case Utility.SEARCH_TRAIN_BY_NUMBER ->
            userInputHandler.isEmptyDepartures(TrainOptions.SEARCH_FOR_TRAIN_BY_NUMBER);
        case Utility.SEARCH_TRAIN_BY_DESTINATION ->
            userInputHandler.isEmptyDepartures(TrainOptions.SEARCH_FOR_TRAIN_BY_DESTINATION);
        case Utility.SET_TIME ->
            userInputHandler.setTime();
        case Utility.QUIT ->
            userInputHandler.quit();
        default ->
            userInputHandler.wrongNumber();
      }
    }
  }

  public static void main(String[] args) {
    TrainDispatchApp trainDispatchApp = new TrainDispatchApp();
    trainDispatchApp.init();
    trainDispatchApp.start();
  }
}




//vise oversikt over togavgangene sortert etter tidspunkt
//legge inn en ny togavgang (ikke mulig å legge inn et tog med tognummer tilsvarende eksisterende tog i listen)
//Tildele spor til en togavgang, ved først å søke opp togavgang basert på tognummer, og så sette spor
//Legge inn forsinkelse på en togavgang, ved å først søke etter etter en gitt togavgang basert på tognummer, og så sette forsinkelse
//søke etter en togavgang basert på tognummer
//søke etter togavgang basert på destinasjon
//oppdatere klokken(tidspunktet på dagen) - ved å spørre bruker etter nytt klokkeslett
//avslutte applikasjonen