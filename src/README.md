# DIT044 Assignment 3 – Source Code

## Project structure

| Class | Responsibility |
|---|---|
| CarApplication | Creates and connects the MVC components. |
| SimulationModel | Manages the simulation state and domain logic. |
| CarController | Handles user requests and delegates to the Model. |
| CarView | Contains the graphical interface and controls. |
| DrawPanel | Displays cars and observes Model changes. |
| Observer | Defines the notification interface. |
| TimerListener | Triggers simulation updates. |
| CarFactory | Handles the creation of cars. |
| CarSnapshot | Provides immutable information about a car. |
| CollisionDetector | Detects collisions with simulation boundaries. |
| WallCollision | Represents information about a detected wall collision. |
| Car | Contains common vehicle behaviour. |
| Volvo240 | Represents a Volvo240. |
| Saab95 | Represents a Saab95 with turbo functionality. |
| Turbo | Defines turbo functionality. |
| Movable | Defines movement functionality. |
| Direction | Represents possible movement directions. |
| CarTest | Contains tests for the simulation. |
| Main | Provides a simple console demonstration. |

The design follows the principles discussed in the course, including encapsulation, polymorphism, separation of concerns, the Single Responsibility Principle and the Open-Closed Principle.