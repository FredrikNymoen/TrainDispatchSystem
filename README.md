[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-24ddc0f5d75046c5622901739e7c5dd533143b0c8e959d652212380cedb1ea36.svg)](https://classroom.github.com/a/sT7H9ZJB)
# Portfolio project IDATA1003 - 2023
This file uses Mark Down syntax. For more information see [here](https://www.markdownguide.org/basic-syntax/).

STUDENT NAME = "Fredrik Nymoen"  
STUDENT ID = "Your ID"

## Project description

This project involved developing a train departure system. It includes functionality such as displaying train departures, adding new departures, assigning tracks to departures, recording delays, searching for departures by train number, searching for departures by destination, and updating the time. The system has some limitations: supporting only one station and handling time within a single day.

## Project structure
Maven project with the following structure:

```
src
├── main
│   └── java
│       └── edu.ntnu.stud
│           ├── station
│           │   └── Station.java
│           ├── traindeparture
│           │   └── TrainDeparture.java
│           ├── userinterface
│           │   ├── InputHandler.java
│           │   ├── InputValidator.java
│           │   └── Printer.java
│           └── utility
│               ├── ColorPrint.java
│               ├── MenuOptions.java
│               ├── TrainOptions.java
│               ├── TypeOfTime.java
│               └── ValidationResponses.java
└── test
    └── java
        └── edu.ntnu.stud
            ├── station
            │   └── StationTest.java
            ├── traindeparture
            │   └── TrainDepartureTest.java
            └── userinterface
                └── InputValidatorTest.java
```


## Link to repository
https://github.com/NTNU-BIDATA-IDATG1003-2023/mappe-idatg1003-traindispatchsystem-FredrikNymoen

## How to run the project

The main class is TraindDispatchApp.java, and therefore starts the system. The system is limited to 24 hours, and will start at the time 00:00. The program will show a list of options, and the user can choose an option by typing the corresponding number. The options are as following:<br>

[Type 1]: Show train departures<br>
[Type 2]: Add train departure<br>
[Type 3]: Set Track for Train Departure<br>
[Type 4]: Delay Train Departure<br>
[Type 5]: Search by Train Number<br>
[Type 6]: Search by Destination<br>
[Type 7]: Update the time<br>
[Type 8]: Quit Application<br>

The user can choose an option by typing the corresponding number, and the program will then execute the corresponding method. The user can quit the application by typing 8.

## How to run the tests

The tests can be run by running the station.StationTest.java, traindeparture.TrainDepartureTest.java and userinterface.InputValidatorTest.java files. The tests can be run by right-clicking the file and choosing F.eks "Run 'StationTest.java'". The tests can also be run by clicking the green play button in the top right corner of the file.

## References

https://www.w3schools.blog/ansi-colors-java
