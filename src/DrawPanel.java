import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.Map;
import java.util.HashMap;
import java.util.Objects;

// Displays the cars and observes the Model for changes
public class DrawPanel extends JPanel implements Observer {
    BufferedImage volvoImage;

    // Requests snapshots from the Model instead of storing mutable cars
    private final SimulationModel model;
    Map<String, BufferedImage> carImages = new HashMap<>();

    // Initialises the panel and loads images once, using the model name as a map key
    public DrawPanel(int x, int y, SimulationModel  model) {
        this.model = model;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        // Print an error message in case file is not found with a try/catch block
        try {
            volvoImage = ImageIO.read(Objects.requireNonNull(DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg")));
            carImages.put("Volvo240", volvoImage);

            BufferedImage saabImage = ImageIO.read(Objects.requireNonNull(DrawPanel.class.getResourceAsStream("pics/Saab95.jpg")));
            carImages.put("Saab95", saabImage);

        } catch (IOException ex)
        {
            ex.printStackTrace();
        }
    }

    // Observer notification only requests a repaint
    @Override
    public void update() {
        repaint();
    }
    // Pull fresh snapshots when Swing paints the panel
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (CarSnapshot car: model.getCars()) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());
            BufferedImage image = carImages.get(car.getModelName());
            g.drawImage(image, x, y, null);
        }
    }
}
