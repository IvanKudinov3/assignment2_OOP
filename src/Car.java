import java.awt.Color;

public abstract class Car implements Movable {

    private int nrDoors;
    private double enginePower;
    private double currentSpeed;
    private Color color;
    private String modelName;
    private double x;
    private double y;
    private Direction direction;


    // Constructor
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

    // However each car has its own speed factor
    public abstract double speedFactor();

    // Fixed
    private void incrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() + speedFactor() * amount;
        if  (currentSpeed > enginePower) {
            currentSpeed = enginePower;
        }
    }
    // Fixed
    private void decrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() - speedFactor() * amount;
        if (currentSpeed < 0) {
            currentSpeed = 0;
        }
    }

    // Fixed
    public void gas(double amount) {
        if (amount >=0 && amount <=1) {
            incrementSpeed(amount);
        }
    }

    // Fixed
    public void brake(double amount) {
        if (amount >=0 && amount <=1) {
            decrementSpeed(amount);
        }
    }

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
        checkForWall();
    }

    private void checkForWall() {
        int x = (int) Math.round(getX());
        int y = (int) Math.round(getY());

        if (x >= 700 && getDirection() == Direction.EAST) {
            stopEngine();
            turnRight();
            turnRight();
            setPosition(700, getY());
            startEngine();
        }

        if (x <= 0 && getDirection() == Direction.WEST) {
            stopEngine();
            turnLeft();
            turnLeft();
            setPosition(0, getY());
            startEngine();
        }

        if (y <= 0 && getDirection() == Direction.SOUTH) {
            stopEngine();
            turnRight();
            turnRight();
            setPosition(getX(), 0);
            startEngine();
        }

        if (y >= 500 && getDirection() == Direction.NORTH) {
            stopEngine();
            turnLeft();
            turnLeft();
            setPosition(getX(), 500);
            startEngine();
        }

    }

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