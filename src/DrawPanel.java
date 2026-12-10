import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.VolatileImage;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements CarUpdateListener {
    private BufferedImage carImage;
    // To keep track of a single car's position
    private ArrayList<Car> cars;

    // Initializes the panel and reads the images
    public DrawPanel(int x, int y, ArrayList<Car> cars) {
        this.cars = cars;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);

    }

    private BufferedImage getCarImage(Car car) {
        try {
            String modelName = car.getModelName();
            carImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/" + modelName + ".jpg"));
            return carImage;
        } catch (IOException ex) {
            ex.printStackTrace(); // Print an error message in case file is not found with a try/catch block
            return null;
        }
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Car car: cars){
            // position to where ot draw is being accessed directly from car class. It is changed already by the car controller, so additional moveit class is redandunt (I removed it).
            g.drawImage(getCarImage(car), (int) car.getPosition().getX(), (int) car.getPosition().getY(), null); // see javadoc for more info on the parameters
        }
    }

    @Override
    public void onCarsUpdated(){
        repaint();
    }
}
