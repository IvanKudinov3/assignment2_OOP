import javax.swing.Timer;
import javax.swing.SwingUtilities;

// Creates and connects the MVC components, then starts the simulation
void main() {
    // Initialisation of Swing components
    SwingUtilities.invokeLater(() -> {

        // Create the Model
        SimulationModel model = new SimulationModel();

        // Create the Controller
        CarController carController = new CarController(model);

        // The DrawPanel receives the Model so it can request snapshots
        DrawPanel drawPanel = new DrawPanel(CarView.X, CarView.Y - 240, model);

        // Register the DrawPanel to receive state changes notification
        model.addObserver(drawPanel);

        // Model uses the Factory to create the two initial cars
        model.addCars("Volvo240");
        model.addCars("Saab95");

        // Create the view
        new CarView("CarSim 1.0", carController, drawPanel);

        // Trigger a simulation update every 50ms
        Timer timer = new Timer(50, new TimerListener(model));
        timer.start();
    });
}
