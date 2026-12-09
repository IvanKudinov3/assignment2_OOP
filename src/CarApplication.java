void main() {
    // Instance of this class
    CarController cc = new CarController();

    // Initialization of CarFactory
    CarFactory factory = new CarFactory();

    // TODO uncomment, and adapt if necessary
    cc.cars.add(factory.createCar("Volvo240"));

    Car saab = factory.createCar("Saab95");
    saab.setPosition(0, 150);
    cc.cars.add(saab);

    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.startTimer();
}
