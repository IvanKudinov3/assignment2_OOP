public class WallCollision {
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
