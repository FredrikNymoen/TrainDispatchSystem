package edu.ntnu.stud;

import edu.ntnu.stud.userInterface.UserInterface;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {
  private UserInterface userInputHandler;


  public void init(){
    userInputHandler = new UserInterface();
  }
  public void start(){
    userInputHandler.printWelcome();
    userInputHandler.makeInitialDepartures();
    userInputHandler.menu();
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