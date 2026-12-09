import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Gets timer events and delegates each simulation step to the Model
public class TimerListener implements ActionListener {
    private final SimulationModel model;

    public TimerListener(SimulationModel model) {
        this.model = model;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        model.update();
    }
}
