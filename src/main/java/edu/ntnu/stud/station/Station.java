package edu.ntnu.stud.station;

import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;


public class Station {
  private LocalTime time=LocalTime.parse("00:00");

  private static HashMap<Integer, TrainDeparture> departures= new HashMap<>();

  public void setDeparture(int trainNumber,String destination,String line,
      LocalTime departureTime,int track){
    TrainDeparture trainDeparture = new TrainDeparture(track,line,trainNumber,destination,departureTime);
    departures.put(trainNumber,trainDeparture);
  }

  public ArrayList<TrainDeparture> getDepartures() {
    ArrayList<TrainDeparture> sortedDepartures = new ArrayList<>();
    int minutesOfTheDay = time.getHour()*60+time.getMinute();
    int minutesForTheRestOfTheDay = 24*60-minutesOfTheDay;
    for (int i = minutesOfTheDay;i<minutesForTheRestOfTheDay;i++) {
      for (TrainDeparture trainDeparture : departures.values()) {
        int trainDepartureTimeInMinutes= trainDeparture.getDepartureTime().getHour()*60+trainDeparture.getDepartureTime().getMinute();
        if (trainDepartureTimeInMinutes==i) {
          sortedDepartures.add(trainDeparture);
        }
      }
    }

    return sortedDepartures;
  }


  public LocalTime getTime() {
    return time;
  }

  public void setTime(LocalTime time) {
    this.time = time;
  }



  public void setTrack(){

  }

  public void setDelay(){

  }

  public void searchForTrainByNumber(){

  }

  public void searchForTrainByDestination(){

  }

}
