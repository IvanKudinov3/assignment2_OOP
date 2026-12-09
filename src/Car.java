import java.awt.Color;

// The state and behaviour for all car types, with own def of speed factor
public abstract class Car implements Movable {

    private final int nrDoors;
    private final double enginePower;
    private double currentSpeed;
    private Color color;
    private final String modelName;
    // Keep coordinates private instead of exposing a mutable position object
    private double x;
    private double y;
    private Direction direction;


    // Constructor - all cars start facing North with no speed
    public Car(int nrDoors, double enginePower, Color color, String modelName) {
        this.nrDoors = nrDoors;
        this.enginePower = enginePower;
        this.color = color;
        this.modelName = modelName;
        currentSpeed = 0;
        this.x = 0;
        this.y = 0;
        direction = Direction.NORTH;
    }

    public int getNrDoors() {
        return nrDoors;
    }

    public double getEnginePower() {
        return enginePower;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public Color getColor() {
        return color;
    }

    public String getModelName() {
        return modelName;
    }

    public void setColor(Color clr) {
        color = clr;
    }

    public Direction getDirection() {
        return direction;
    }

    // Start and stopping are represented by speed, not yet a separate engine state
    public void startEngine() {
        currentSpeed = 0.1;
    }

    public void stopEngine() {
        currentSpeed = 0;
    }


    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }
    public void setPosition(double x, double y){
        this.x = x;
        this.y = y;
    }

    // Subclasses provide the speed factor used by the shared acceleration and braking logic
    public abstract double speedFactor();

    // Limit speed to the engine power
    private void incrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() + speedFactor() * amount;
        if  (currentSpeed > enginePower) {
            currentSpeed = enginePower;
        }
    }
    // Prevent braking from making the speed negative
    private void decrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() - speedFactor() * amount;
        if (currentSpeed < 0) {
            currentSpeed = 0;
        }
    }

    // Only accept amounts between 0 and 1 when accelerating
    public void gas(double amount) {
        if (amount >=0 && amount <=1) {
            incrementSpeed(amount);
        }
    }

    // Only accepts amounts between 0 and 1 when braking
    public void brake(double amount) {
        if (amount >=0 && amount <=1) {
            decrementSpeed(amount);
        }
    }

    // Move according to the current direction. Model handles wall collision
    @Override
    public void move() {
        if (direction == Direction.NORTH) {
            y += currentSpeed;
        }  else if (direction == Direction.EAST) {
            x += currentSpeed;
        }  else if (direction == Direction.SOUTH) {
            y -= currentSpeed;
        }  else if (direction == Direction.WEST) {
            x -= currentSpeed;
        }
    }

    // Two right turns reverse the direction
    public void reverseDirection() {
        turnRight();
        turnRight();
    }

    @Override
    public void turnLeft() {
        if (direction == Direction.NORTH) {
            direction = Direction.WEST;
        }   else if (direction == Direction.WEST)  {
            direction = Direction.SOUTH;
        }   else if (direction == Direction.SOUTH) {
            direction = Direction.EAST;
        }   else if (direction == Direction.EAST) {
            direction = Direction.NORTH;
        }
    }


    @Override
    public void turnRight() {
        if (direction == Direction.NORTH) {
            direction = Direction.EAST;
        }   else if (direction == Direction.EAST)  {
            direction = Direction.SOUTH;
        }   else if (direction == Direction.SOUTH) {
            direction = Direction.WEST;
        }   else if (direction == Direction.WEST) {
            direction = Direction.NORTH;
        }
    }
}