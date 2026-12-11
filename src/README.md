# DIT044 Assignment 1

The components are wired in the CarApplication class. 

The design fixes a number of issues that it had in the beginning. The main one is the dependency between CarView -> Controller and
Controller -> CarView. The controller acts as a listener and whenever a button is clicked in CarView (the buttons are in view) -
Controller responds. DrawPanel also acts as a listener inside of the internal class Time Listener in CarController, it updates 
upon a change in CarController. In addition, the usage of interfaces and listeners allow for a lower coupling.

The design is imperfect and still has an issue. The main one is the thick CarController. Model (car) is being controlled
by the controller instead of using a listener to respond to an action. 
