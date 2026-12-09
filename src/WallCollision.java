// Holds the car and wall involved in a detected collision
public class WallCollision {
    // the reference cannot be reassigned but the car remains mutable
    private final Car car;
    private final Direction wall;

    public WallCollision(Car car, Direction wall) {
        this.car = car;
        this.wall = wall;
    }

    public Car getCar() {
        return car;
    }
    public Direction getWall() {
        return wall;
    }
}
