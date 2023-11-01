package edu.ntnu.stud;

import edu.ntnu.stud.visualization.Visualization;
import java.util.Scanner;
import edu.ntnu.stud.station.Station;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {
  private Visualization visualization;
  private Station station;
  private Scanner inputReader;
  private String choice="0";


  public void init(){
    visualization = new Visualization();
    station = new Station();
    inputReader = new Scanner(System.in);
  }
  public void start(){
    while (!choice.equals("8")){
      visualization.menu();
      choice=inputReader.nextLine();

      switch (choice){
        case "1"-> visualization.getDepartures();
        case "2"-> visualization.setDeparture();
        case "3"-> visualization.setTrack();
        case "4"-> visualization.setDelay();
        case "5"-> visualization.searchForTrainByNumber();
        case "6"-> visualization.searchForTrainByDestination();
        case "7"-> visualization.setTime();
        case "8"-> visualization.quit();
        default-> visualization.wrongNumber();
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