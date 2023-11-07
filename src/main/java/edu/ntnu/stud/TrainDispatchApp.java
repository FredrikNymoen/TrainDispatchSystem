package edu.ntnu.stud;

import edu.ntnu.stud.userInputHandler.UserInputHandler;
import java.util.Scanner;
import edu.ntnu.stud.station.Station;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {
  private UserInputHandler userInputHandler;
  private Station station;
  private Scanner inputReader;
  private String choice="0";


  public void init(){
    userInputHandler = new UserInputHandler();
    station = new Station();
    inputReader = new Scanner(System.in);
  }
  public void start(){
    while (!choice.equals("8")){
      userInputHandler.menu();
      choice=inputReader.nextLine();

      switch (choice){
        case "1"-> userInputHandler.getDepartures();
        case "2"-> userInputHandler.setDeparture();
        case "3"-> userInputHandler.setTrack();
        case "4"-> userInputHandler.setDelay();
        case "5"-> userInputHandler.searchForTrainByNumber();
        case "6"-> userInputHandler.searchForTrainByDestination();
        case "7"-> userInputHandler.setTime();
        case "8"-> userInputHandler.quit();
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