/*
 * Handles user input and delegates simulation operations
 * to the SimulationModel
 */

public class CarController {

    // Controller delegates to the Model instead of storing cars itself
    private final SimulationModel model;

    public CarController(SimulationModel model) {
        this.model = model;
    }

    // The buttons call these methods
    public void gas(int amount) {
        model.gas(amount);
    }

    public void brake(int amount) {
        model.brake(amount);
    }

    public void turnRight() {
        model.turnRight();
    }

    public void turnLeft() {
        model.turnLeft();
    }

    public void stopAllCars() {
        model.stopAllCars();
    }

    public void startAllCars() {
        model.startAllCars();
    }

    public void turboOn() {
        model.setTurboOn();
    }

    public void turboOff() {
        model.setTurboOff();
    }

    // Car creation is the responsibility of the Model
    public void addCar(String modelName) {
        model.addCars(modelName);
    }

    // Car removal is the responsibility of the model
    public void removeCar() {
        model.removeCar();
    }
}
