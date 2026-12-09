import java.util.List;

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
    }
}