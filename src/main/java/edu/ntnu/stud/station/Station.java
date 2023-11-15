package edu.ntnu.stud.station;

import edu.ntnu.stud.trainDeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;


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
    TrainDeparture trainDeparture = departures.get(trainNumber);
    trainDeparture.setTrack(track);
  }


  public void setDelay(int trainNumber,LocalTime delay){
    departures.get(trainNumber).setDelay(delay);
  }

  public TrainDeparture searchForTrainByNumber(int trainNumber){
    return departures.get(trainNumber);
  }

  public Iterator<TrainDeparture> searchForTrainByDestination(String destination){
    return departures.values()
            .stream().filter(traindeparture -> traindeparture.getDestination().equals(destination))
            .toList().iterator();
  }


  /*public List<TrainDeparture> getSortedDepartures() {
    return departures.values().stream() //gjør om til stream
        .filter(traindeparture -> !traindeparture.getDepartureTime().isBefore(time)) //filtrerer ut alle avganger som er før klokken
        .sorted(Comparator.comparing(TrainDeparture::getDepartureTime)) //sorterer etter avgangstid
        .collect(Collectors.toCollection(ArrayList::new)); //legger tilbake i en arraylist
  }

   */
  public Iterator<TrainDeparture> getSortedDepartures() {
    return departures.values().stream() // Convert to stream
        .filter(trainDeparture -> !trainDeparture.getDepartureTime().isBefore(time)) // Filter out departures before the specified time
        .sorted(Comparator.comparing(TrainDeparture::getDepartureTime)) // Sort by departure time
        .toList() // Collect into a list
        .iterator(); // Obtain iterator from the list
  }

  public boolean checkIfTrainNumberExist(int trainNumber){
    return departures.containsKey(trainNumber);
  }
}
