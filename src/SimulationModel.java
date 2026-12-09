import java.util.ArrayList;
import java.util.List;

// Owns the simulation state and rules without the Controller
public class SimulationModel {
    // Boundaries and a max number of cars allowed
    private static final int WIDTH = 700;
    private static final int HEIGHT = 500;
    private static final int MAX_CARS = 10;

    // The mutable car collection is kept inside the Model
    private final ArrayList<Car> cars;
    private final CollisionDetector collisionDetector;
    private final List<Observer> observers;
    private final CarFactory carFactory;

    public SimulationModel() {
        cars = new ArrayList<>();
        observers = new ArrayList<>();
        collisionDetector = new CollisionDetector(WIDTH, HEIGHT);
        carFactory = new CarFactory();
    }

    // Observer management
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }

    // Car collection management
    public void addCars(String model) {
        if (cars.size() >= MAX_CARS) {
            return;
        }

        Car car = carFactory.createCar(model);
        car.setPosition(0, (cars.size() * 150) % HEIGHT);
        cars.add(car);

        notifyObservers();
    }

    public void removeCar() {
        if (cars.isEmpty()) {
            return;
        }

        cars.removeLast();

        notifyObservers();
    }

    // Builds snapshots instead of giving access to the cars
    public List<CarSnapshot> getCars() {
        List<CarSnapshot> snapshots = new ArrayList<>();

        for (Car car : cars) {
            snapshots.add(new CarSnapshot(
                    car.getModelName(),
                    car.getX(),
                    car.getY(),
                    car.getCurrentSpeed()
            ));
        }

        return List.copyOf(snapshots);
    }

    // Acceleration and braking according to the range expected by the Car
    public void gas(int amount) {
        double gas = ((double) amount) / 100;

        for (Car car : cars) {
            car.gas(gas);
        }

        notifyObservers();
    }

    public void brake(double amount) {
        double brake = amount / 100;

        for (Car car : cars) {
            car.brake(brake);
        }

        notifyObservers();
    }

    // Direction control
    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }

        notifyObservers();
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }

        notifyObservers();
    }

    // Engine control
    public void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }

        notifyObservers();
    }

    public void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }

        notifyObservers();
    }

    // Turbo control only for the cars that support this
    public void setTurboOn() {
        for (Car car : cars) {
            if (car instanceof Turbo turboCar) {
                turboCar.setTurboOn();
            }
        }

        notifyObservers();
    }

    public void setTurboOff() {
        for (Car car : cars) {
            if (car instanceof Turbo turboCar) {
                turboCar.setTurboOff();
            }
        }

        notifyObservers();
    }

    // Simulation step: move, detect collisions, resolve and notify the observer
    public void update() {
        for (Car car : cars) {
            car.move();
        }

        List<WallCollision> collisions =
                collisionDetector.checkForWall(cars);

        for (WallCollision collision : collisions) {
            handleWallCollision(collision);
        }

        notifyObservers();
    }

    // Handle a detected wall collision separate from the detection logic
    private void handleWallCollision(WallCollision collision) {
        Car car = collision.getCar();

        car.stopEngine();
        car.reverseDirection();


        switch (collision.getWall()) {
            case EAST -> car.setPosition(WIDTH, car.getY());
            case WEST -> car.setPosition(0, car.getY());
            case SOUTH -> car.setPosition(car.getX(), 0);
            case NORTH -> car.setPosition(car.getX(), HEIGHT);
        }

        car.startEngine();
    }


}
