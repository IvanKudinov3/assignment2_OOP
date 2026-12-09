// Stores a car state at one moment so the View does not receive a mutable Car
public final class CarSnapshot {
    // All values are fixed, with no setters
    private final String modelName;
    private final double x;
    private final double y;
    private final double currentSpeed;

    // Copy the values supplied by the Model, not the original car reference
    public CarSnapshot(String modelName, double x, double y, double currentSpeed) {
        this.modelName = modelName;
        this.x = x;
        this.y = y;
        this.currentSpeed = currentSpeed;
    }

    public String getModelName() {
        return modelName;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }
}
