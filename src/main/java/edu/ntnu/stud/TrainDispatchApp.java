package edu.ntnu.stud;

import edu.ntnu.stud.stringUtility.StringUtility;
import edu.ntnu.stud.userInputHandler.UserInputHandler;
import java.util.Scanner;
import edu.ntnu.stud.station.Station;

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
    while (!choice.equals(StringUtility.QUIT)){
      userInputHandler.menu();
      choice=inputReader.nextLine();

      switch (choice){
        case StringUtility.SHOW_DEPARTURES -> userInputHandler.getDepartures();
        case StringUtility.SET_DEPARTURE -> userInputHandler.setDeparture();
        case StringUtility.SET_TRACK ->  userInputHandler.setTrack();
        case StringUtility.SET_DELAY -> userInputHandler.setDelay();
        case StringUtility.SEARCH_TRAIN_BY_NUMBER -> userInputHandler.searchForTrainByNumber();
        case StringUtility.SEARCH_TRAIN_BY_DESTINATION -> userInputHandler.searchForTrainByDestination();
        case StringUtility.SET_TIME -> userInputHandler.setTime();
        case StringUtility.QUIT -> userInputHandler.quit();
        default-> userInputHandler.wrongNumber();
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