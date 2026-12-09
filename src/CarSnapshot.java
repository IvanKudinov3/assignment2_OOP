public final class CarSnapshot {
    private final String modelName;
    private final double x;
    private final double y;
    private final double currentSpeed;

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
