# Train Dispatch System

A comprehensive train departure management system built in Java that provides real-time tracking and management of train departures at a railway station.

![Train Dispatch System](images/trainDispatchSystem.png)

## Features

- **Display train departures** - View all scheduled departures in a clear, organized format
- **Add new departures** - Register new train departures with destination, departure time, and train details
- **Track assignment** - Assign and manage platform tracks for departures
- **Delay management** - Record and track delays for departures
- **Search functionality** - Find departures by train number or destination
- **Time management** - Update system time and handle time-based operations
- **Interactive CLI** - User-friendly command-line interface with menu-driven navigation

The system is designed for single-station operations and handles scheduling within a 24-hour period.

*Developed as a portfolio project for IDATA1003 Programming 1 at NTNU (2023)*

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
