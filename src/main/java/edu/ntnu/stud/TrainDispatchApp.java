package edu.ntnu.stud;

import edu.ntnu.stud.visualization.Visualization;
import java.util.Scanner;
import edu.ntnu.stud.station.Station;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {

  public static void main(String[] args) {
    Visualization visualization = new Visualization();
    Station station = new Station();
    //vise oversikt over togavgangene sortert etter tidspunkt
    //legge inn en ny togavgang (ikke mulig å legge inn et tog med tognummer tilsvarende eksisterende tog i listen)
    //Tildele spor til en togavgang, ved først å søke opp togavgang basert på tognummer, og så sette spor
    //Legge inn forsinkelse på en togavgang, ved å først søke etter etter en gitt togavgang basert på tognummer, og så sette forsinkelse
    //søke etter en togavgang basert på tognummer
    //søke etter togavgang basert på destinasjon
    //oppdatere klokken(tidspunktet på dagen) - ved å spørre bruker etter nytt klokkeslett
    //avslutte applikasjonen

    int choice=0;
    Scanner inputReader = new Scanner(System.in);

    while (choice!=8){
      visualization.menu();
      choice=inputReader.nextInt();

      switch (choice){
        case 1-> visualization.getDepartures();
        case 2-> visualization.setDeparture();
        case 3-> visualization.setTrack();
        case 4-> visualization.setDelay();
        case 5-> visualization.searchForTrainByNumber();
        case 6-> visualization.searchForTrainByDestination();
        case 7-> visualization.setTime();
        case 8-> visualization.quit();
        default-> visualization.wrongNumber();
      }


    }


  }
}
