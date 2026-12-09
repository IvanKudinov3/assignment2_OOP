# DIT044 Assignment 3 – Design Patterns and Refactoring

Assignment 3 in the course DIT044 Object-oriented Programming.

## Project description

This project is a Java car simulator based on the implementation from Assignments 1 and 2. The main purpose of Assignment 3 is to improve the existing design by applying object-oriented design principles and design patterns.

## Design improvements

- MVC architecture with separated Model, View, Controller and Application responsibilities.
- Observer pattern using the Pull approach.
- Factory for creating different types of cars.
- Separation of movement, collision detection and collision response.
- Improved encapsulation through immutable car snapshots.
- Turbo interface to reduce dependencies on concrete car classes.
- Improved cohesion and reduced coupling between classes.

## Functionality

- Start and stop cars.
- Accelerate and brake.
- Turn left and right.
- Enable and disable turbo on supported cars.
- Detect and respond to wall collisions.
- Add and remove cars, with a maximum of 10 cars.

## Running the application

Open the project in IntelliJ IDEA and run CarApplication.java.

The project was developed and tested using Java 27.

## Testing

Run CarTest.java to execute the tests.

All 22 tests passed, including tests for car behaviour, collision detection, car collection management, Observer notifications and snapshot immutability.

## UML diagrams

- Assignment 2 - Task 2  – Assignment 2 design analysis.
- Assignment 2 - Task 4 - Proposed improvements from Assignment 2
- Assignment 3 - UML Tasks 2 and 3.drawio – Refactored design using MVC and design patterns.
