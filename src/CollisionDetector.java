import java.util.List;
import java.util.ArrayList;

// Detects wall collision without changing the state of any car
public class CollisionDetector {
    private final int width;
    private final int height;

    public CollisionDetector(int width, int height) {
        this.width = width;
        this.height = height;
    }

    // Return the affected cars and walls for the Model
    public List<WallCollision> checkForWall(List<Car> cars) {
        List<WallCollision> collisions = new ArrayList<>();
        for (Car car : cars) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());

            // Reports a wall only "if"
            if (x >= width && car.getDirection() == Direction.EAST) {
                  collisions.add(new WallCollision(car, Direction.EAST));
            } else if (x <= 0 && car.getDirection() == Direction.WEST) {
                  collisions.add(new WallCollision(car, Direction.WEST));
            } else if (y <= 0 && car.getDirection() == Direction.SOUTH) {
                  collisions.add(new WallCollision(car, Direction.SOUTH));
            } else if (y >= height && car.getDirection() == Direction.NORTH) {
                  collisions.add(new WallCollision(car, Direction.NORTH));
            }
        }
        // No wall collisions were detected
        return collisions;
    }
}
