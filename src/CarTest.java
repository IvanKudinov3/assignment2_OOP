import java.util.List;
import java.util.ArrayList;

// Tests car behaviour and wall detection
class CarTest {
    private static void reportResult(String testName, boolean success) {
        IO.println((success ? "SUCCESS: " : "FAILURE: ") + testName);
    }

    /** Tests whether a Saab95 with turbo enabled
     *  gains more speed than one without.
     */
    private static void testTurbo() {
        Saab95 slowSaab = new Saab95();
        Saab95 fastSaab = new Saab95();
        fastSaab.setTurboOn();
        slowSaab.setTurboOff();
        fastSaab.gas(0.5);
        slowSaab.gas(0.5);
        boolean result = slowSaab.getCurrentSpeed() < fastSaab.getCurrentSpeed();
        reportResult("Turbo yields more speed", result);
    }

    // Test StartEngine
    private static void testStartEngine() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();

        boolean result = volvo240.getCurrentSpeed() == 0.1;
        reportResult("Start engine sets speed to 0.1", result);
    }

    // Test StopEngine
    private static void testStopEngine() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();
        volvo240.stopEngine();

        boolean result = volvo240.getCurrentSpeed() == 0.0;
        reportResult("Stop engine sets speed to 0.0", result);
    }

    // Test Movement
    private static void testMovement() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();
        volvo240.move();

        boolean result1 = volvo240.getX() == 0.0;
        boolean result2 = volvo240.getY() == 0.1;
        boolean result3 = volvo240.getDirection() == Direction.NORTH;

        reportResult("Volvo240 is moving", result1&&result2&&result3);
    }

    // Test turnRight
    private static void testTurnRight() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.turnRight();

        boolean result1 = volvo240.getX() == 0.0;
        boolean result2 = volvo240.getY() == 0.0;
        boolean result3 = volvo240.getDirection() == Direction.EAST;

        reportResult("While facing north, turning right, you will be facing", result1&&result2&&result3);
    }

    // Test turnLeft
    private static void testTurnLeft() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.turnLeft();

        boolean result1 = volvo240.getX() == 0.0;
        boolean result2 = volvo240.getY() == 0.0;
        boolean result3 = volvo240.getDirection() == Direction.WEST;

        reportResult( "While facing north, turning left, you will be facing", result1&&result2&&result3);

    }

    // Test whether negative Gas is ignored
    private static void testNegativeGas() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();

        double speedBefore = volvo240.getCurrentSpeed();

        volvo240.gas(-0.5);

        boolean result = volvo240.getCurrentSpeed() ==speedBefore;

        reportResult("Negative gas does not change speed",result);
    }

    // Test whether negative Brake is ignored
    public static void testNegativeBrake() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();

        double speedBefore = volvo240.getCurrentSpeed();

        volvo240.brake(-0.5);

        boolean result = volvo240.getCurrentSpeed() ==speedBefore;

        reportResult("Negative brake does not change speed",result);
    }

    // Test continue braking does not make the speed negative
    private static void testBrakeNeverNegative () {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();
        volvo240.brake(1);

        boolean result = volvo240.getCurrentSpeed() >=0.0;
        reportResult("Braking will never get currentSpeed to be negative",result);
    }

    // Test currentSpeed never exceeds EnginePower
    private static void testGasNeverExceedsEnginePower() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();
        for (int i= 0; i< 100; i++){
            volvo240.gas(1);
        }

        boolean result = volvo240.getCurrentSpeed() <= volvo240.getEnginePower();

        reportResult("Gas does not exceed engine power", result);
    }

    // Tests gas input above 1
    private static void  testGasAboveOne() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();

        double speedBefore = volvo240.getCurrentSpeed();

        volvo240.gas(1.5);

        boolean result = volvo240.getCurrentSpeed()  == speedBefore;

        reportResult("Gas above 1 does not change speed", result);
    }

    // Test brake input above 1
    private static void  testBrakeAboveOne() {
        Volvo240 volvo240 = new Volvo240();

        volvo240.startEngine();

        double speedBefore = volvo240.getCurrentSpeed();

        volvo240.brake(1.5);

        boolean result = volvo240.getCurrentSpeed()  == speedBefore;

        reportResult("Brake above 1 does not change speed", result);
    }

    // Test Saab95
    private static void testSaabBrakeNeverNegative() {
        Saab95 saab95 = new Saab95();

        saab95.startEngine();
        saab95.brake(1);

        boolean result = saab95.getCurrentSpeed() >= 0.0;

        reportResult("Saab braking never makes speed negative", result);
    }

    // Test turboOff
    private static void testTurboOff() {
        Saab95 saab95 = new Saab95();

        double speedBefore = saab95.speedFactor();
        saab95.setTurboOn();
        double speedWithTurbo = saab95.speedFactor();
        saab95.setTurboOff();
        double speedWithTurboOff = saab95.speedFactor();

        boolean result = speedBefore == speedWithTurboOff&& speedWithTurbo > speedBefore ;
        reportResult("Turbo off restores original speed factor", result);

    }

    // Test WallCollision
    private static void testWallCollision() {
        CollisionDetector detector = new CollisionDetector(700, 500);
        Volvo240 volvo = new Volvo240();

        // No collision
        volvo.setPosition(100, 100);
        List<WallCollision> collisions = detector.checkForWall(List.of(volvo));
        boolean result1 = collisions.isEmpty();

        // NORTH wall
        volvo.setPosition(100, 500);
        collisions = detector.checkForWall(List.of(volvo));
        boolean result2 = collisions.size() == 1
                && collisions.getFirst().getWall() == Direction.NORTH
                && collisions.getFirst().getCar() == volvo;

        // EAST wall
        volvo.turnRight();
        volvo.setPosition(700, 100);
        collisions = detector.checkForWall(List.of(volvo));
        boolean result3 = collisions.size() == 1
                && collisions.getFirst().getWall() == Direction.EAST
                && collisions.getFirst().getCar() == volvo;

        // SOUTH wall
        volvo.turnRight();
        volvo.setPosition(100, 0);
        collisions = detector.checkForWall(List.of(volvo));
        boolean result4 = collisions.size() == 1
                && collisions.getFirst().getWall() == Direction.SOUTH
                && collisions.getFirst().getCar() == volvo;

        // WEST wall
        volvo.turnRight();
        volvo.setPosition(0, 100);
        collisions = detector.checkForWall(List.of(volvo));
        boolean result5 = collisions.size() == 1
                && collisions.getFirst().getWall() == Direction.WEST
                && collisions.getFirst().getCar() == volvo;

        boolean result = result1 && result2 && result3
                && result4 && result5;

        reportResult("Wall collision detection works correctly", result);
    }

    // Tests that cars can be added through the Controller
    private static void testAddCar() {
        SimulationModel model = new SimulationModel();
        CarController controller = new CarController(model);

        controller.addCar("Volvo240");
        controller.addCar("Saab95");

        List<CarSnapshot> cars = model.getCars();

        boolean result = cars.size() == 2
                && cars.getFirst().getModelName().equals("Volvo240")
                && cars.getLast().getModelName().equals("Saab95");

        reportResult("Cars are added correctly", result);
    }

    // Tests that the most recently added car is removed
    private static void testRemoveCar() {
        SimulationModel model = new SimulationModel();
        CarController controller = new CarController(model);

        controller.addCar("Volvo240");
        controller.addCar("Saab95");

        controller.removeCar();

        List<CarSnapshot> cars = model.getCars();

        boolean result = cars.size() == 1
                && cars.getFirst().getModelName().equals("Volvo240");

        reportResult("Last added car is removed correctly", result);
    }

    // Tests that the simulation cannot load more than 10 cars
    private static void testMaximumCars() {
        SimulationModel model = new SimulationModel();
        CarController controller = new CarController(model);

        for (int i = 0; i < 10; i++) {
            controller.addCar("Volvo240");
        }

        boolean result1 = model.getCars().size() == 10;

        controller.addCar("Saab95");

        boolean result2 = model.getCars().size() == 10;

        reportResult("Maximum limit of 10 cars is respected",
                result1 && result2);
    }

    // Tests that removing a car from an empty collection won't break the app
    private static void testRemoveFromEmpty() {
        SimulationModel model = new SimulationModel();
        CarController controller = new CarController(model);

        controller.addCar("Volvo240");
        controller.removeCar();
        controller.removeCar();

        boolean result = model.getCars().isEmpty();

        reportResult("Removing from an empty collection is safe", result);
    }

    // Tests that registered observers receive simulation updates
    private static void testObserver() {
        SimulationModel model = new SimulationModel();
        List<Integer> observedCounts = new ArrayList<>();

        Observer observer = () -> observedCounts.add(model.getCars().size());

        model.addObserver(observer);

        model.addCars("Volvo240");
        model.update();
        model.removeCar();
        model.removeCar();

        boolean result1 = observedCounts.equals(List.of(1, 1, 0));

        // A not registered observer no longer receive updates.
        model.removeObserver(observer);
        model.addCars("Saab95");

        boolean result2 = observedCounts.size() == 3;

        reportResult("Observer notifications work correctly",
                result1 && result2);
    }

    // Tests that an existing snapshot does not change when a car moves
    private static void testSnapshotImmutability() {
        SimulationModel model = new SimulationModel();
        model.addCars("Volvo240");

        List<CarSnapshot> snapshots = model.getCars();
        CarSnapshot before = snapshots.getFirst();

        model.startAllCars();
        model.gas(50);
        model.update();

        CarSnapshot after = model.getCars().getFirst();

        boolean result1 = before.getX() == 0
                && before.getY() == 0
                && before.getCurrentSpeed() == 0;

        boolean result2 = after.getY() > before.getY()
                && after.getCurrentSpeed() > before.getCurrentSpeed();

        // The returned collection can not be modified
        boolean result3 = false;

        try {
            snapshots.clear();
        } catch (UnsupportedOperationException e) {
            result3 = true;
        }

        reportResult("Car snapshots are protected from modification",
                result1 && result2 && result3);
    }

    // Tests that the Model reverses a car after hitting a wall.
    private static void testCollisionResponse() {
        SimulationModel model = new SimulationModel();
        model.addCars("Volvo240");

        model.startAllCars();

        for (int i = 0; i < 8; i++) {
            model.gas(100);
        }

        // Move the car until it reaches the NORTH wall
        for (int i = 0; i < 100; i++) {
            model.update();

            if (model.getCars().getFirst().getY() >= 500) {
                break;
            }
        }

        double positionAtWall = model.getCars().getFirst().getY();

        boolean result1 = positionAtWall == 500;

        model.update();

        double positionAfterCollision = model.getCars().getFirst().getY();

        boolean result2 = positionAfterCollision < positionAtWall;

        reportResult("Model handles wall collision correctly",
                result1 && result2);
    }

    // Run all the tests
    static void main() {
        testTurbo();
        testStartEngine();
        testStopEngine();
        testMovement();
        testTurnRight();
        testTurnLeft();
        testNegativeGas();
        testNegativeBrake();
        testBrakeNeverNegative();
        testGasNeverExceedsEnginePower();
        testGasAboveOne();
        testBrakeAboveOne();
        testSaabBrakeNeverNegative();
        testTurboOff();
        testWallCollision();
        testAddCar();
        testRemoveCar();
        testMaximumCars();
        testRemoveFromEmpty();
        testObserver();
        testSnapshotImmutability();
        testCollisionResponse();
    }
}