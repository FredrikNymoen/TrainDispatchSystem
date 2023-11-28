package edu.ntnu.stud.station;

import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;


public class Station {
  private LocalTime time=LocalTime.parse("00:00");

  private HashMap<Integer, TrainDeparture> departures;

  public Station()
  {
    departures= new HashMap<>();
  }

  public void setDeparture(int trainNumber,String destination,String line,
      LocalTime departureTime){
    TrainDeparture trainDeparture = new TrainDeparture(line,trainNumber,destination,departureTime);
    departures.put(trainNumber,trainDeparture);
  }

  public LocalTime getTime() {
    return time;
  }

  public void setTime(LocalTime time) {
    this.time = time;
  }

  public void setTrack(int trainNumber,int track){
    departures.get(trainNumber).setTrack(track);
  }

  public void setDelay(int trainNumber,LocalTime delay){
    departures.get(trainNumber).setDelay(delay);
  }

  public TrainDeparture searchForTrainByNumber(int trainNumber){
    return departures.get(trainNumber);
  }

  public Iterator<TrainDeparture> searchForTrainByDestination(String destination){
    return departures.values().stream()
        .filter(traindeparture -> traindeparture.getDestination().equals(destination))
        .sorted(Comparator.comparing(TrainDeparture::getDepartureTime)) // Sort by original departure time
        .toList() // Collect into a list
        .iterator(); // Obtain iterator from the list
  }

  public Iterator<TrainDeparture> getSortedDepartures() {
    return departures.values().stream() // Convert to stream
        .sorted(Comparator.comparing(TrainDeparture::getDepartureTime)) // Sort by original departure time
        .toList() // Collect into a list
        .iterator(); // Obtain iterator from the list
  }

  public boolean checkIfTrainNumberExist(int trainNumber){
    return departures.containsKey(trainNumber);
  }

  public void removeTrain(int trainNumber){
    departures.remove(trainNumber);
  }
}
