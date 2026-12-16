# Assignment 3 – Design Patterns and Refactoring

## Task 1 – Refactoring

We introduced `ITurbo` to decouple the controller's handling of turbo behavior from `Saab95`.

We decided not to implement `CarFactory` because the current object creation is simple, and we prioritized simplicity over extra abstraction given the current requirements. We also skipped extracting `TimerListener` because its behavior was limited and specific to `CarController`, even though this keeps the controller thicker.

We prioritized simplicity because these changes provided a starting point for further improvements in the following tasks.

## Task 2 – Model-View-Controller

In the previous implementation, `CarController` was thick and tightly coupled to the view. It maintained the car collection, ran the simulation timer, handled user input and requested the view to update.

Our proposed design in Assignment 2 included introducing a turbo interface to reduce the dependency on `Saab95`. We also proposed introducing a `CarFactory` and a separate `TimerListener`, but we decided against implementing these two changes.

We introduced `CarUpdateListener` and `CarViewListener` to weaken these dependencies. By using these listener interfaces, we removed the direct circular dependency between the controller and the view and improved dependency inversion.

We introduced the Observer pattern, where `CarController` is the subject and `DrawPanel` is the observer. The controller sends notifications through `CarUpdateListener`, and `DrawPanel` repaints when notified.

The car collection, car movement and simulation updates still remain in `CarController`. As we acknowledged during our presentation to Franca, the controller is still thick. Introducing a separate simulation model would be the next improvement.

## Task 3 – More design patterns

### Observer

We used the Observer pattern so that `DrawPanel` updates when the simulation changes. This also reduced coupling. We kept a single observer because only one view needs updates for now. Supporting multiple observers could be considered as a future improvement.

### Factory / Factory Method

We considered using the Factory pattern to separate car creation from the rest of the application. However, the existing car creation logic was simple, and we did not consider the additional abstraction justified at this stage. A Factory could become useful if the car creation requirements became more complex.

### Bridge

We did not use Bridge because our car hierarchy works for now, and we do not yet have independently varying parts in this code. Bridge could be considered in the future if the need for independently varying car components arises.

## Task 4 – Refactoring again

We refactored the code again by implementing the two listener interfaces, `CarViewListener` and `CarUpdateListener`, and a simplified Observer pattern. The `ITurbo` interface had already been implemented in Task 1. We implemented the main changes from our updated UML design while consciously leaving the controller thicker than ideal. This was a design trade-off we accepted.

## Task 5 – Extend the user interface

We chose to add and remove only one type of car, `Volvo240`, one car at a time. We kept `Saab95` permanently in the GUI. We set the maximum capacity of the car list to five cars, including the Saab that we kept permanently.

When the list reaches five cars, the Add car button has no effect. When no Volvo remains, the Remove car button has no effect because we decided not to remove the Saab.

We also modified existing code in the controller, view and listener interfaces to implement this functionality. We accepted the limitations regarding the Open-Closed Principle (OCP) as a design trade-off for now.