import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in an appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController implements CarViewListener{
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    // private DrawPanel frame;
    // cars represents the collection of instances of Models of the MVC pattern
    private ArrayList<Car> cars = new ArrayList<>();
    private CarUpdateListener updateListener; //CarUpdateListener listens to the car, whenever action is performed, it updates the panel.

    public void startTimer() {
        this.timer.start();
    }


    private class TimerListener implements ActionListener {

        public void actionPerformed(ActionEvent e) {

            for (Car car : cars) {
                car.move();
                car.CheckForWall();


            }
            updateListener.onCarsUpdated();
        }
    }

    public CarController(){
        addCar(new Saab95());
    }

    public void setUpdateListener(CarUpdateListener l) {
        this.updateListener = l;
    }


    public ArrayList<Car> GetCars(){
        return cars;
    }

    @Override
    public void createVolvo(){
        if (cars.size() == 5)
            return;
        else
            cars.add(new Volvo240());
    }

    @Override
    public void removeVolvo(){
        for(Car car: cars ){
            if (car instanceof Volvo240) {
                cars.remove(car);
                break;
            }
        }
    }
    public void addCar(Car car){
        if (cars.size() == 5)
            return;
        else
            cars.add(car);
    }

    @Override
    public void gas(int amount) {
        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }
    }



    public void turnRight(){
        for (Car car : cars) {
            car.turnRight();
        }
    }
    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void brake(double amount){
        double brake = ( amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }
    public void startEngine() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void stopEngine(){
        for(Car car : cars){
            car.stopEngine();
        }
    }

    public void turboOn(){
        for(Car car : cars){
            if (car instanceof ITurbo)
                ((ITurbo)car).setTurboOn(); //Downcasting to ITurbo after checking if the car has Turbo then turning on/off turbo
        }
    }

    public void turboOff(){
        for(Car car : cars){
            if (car instanceof ITurbo)
                ((ITurbo)car).setTurboOff();
        }
    }
}
