import javax.swing.*;
import java.awt.*;

/**
 * Creates the window and controls for the car simulator
 * Button events are passed to the Controller, while DrawPanel displays the car
 **/

public class CarView extends JFrame {
    public static final int X = 800;
    public static final int Y = 800;

    // The controller handles actions instead of changing cars directly
    private final CarController carC;

    private final DrawPanel drawPanel;

    JPanel controlPanel = new JPanel();

    JPanel gasPanel = new JPanel();
    JSpinner gasSpinner;
    int gasAmount = 50;
    JLabel gasLabel = new JLabel("Amount of gas/brake");
    int brakeAmount = 50;


    JButton gasButton = new JButton("Gas");
    JButton brakeButton = new JButton("Brake");
    JButton leftButton = new JButton("← Turn left ←");
    JButton rightButton = new JButton("→ Turn right →");
    JButton turboOnButton = new JButton("Saab Turbo on");
    JButton turboOffButton = new JButton("Saab Turbo off");

    JButton startButton = new JButton("Start all cars");
    JButton stopButton = new JButton("Stop all cars");
    JButton addCarButton = new JButton("Add car");
    JButton removeCarButton = new JButton("Remove car");

    // Receive the Controller and DrawPanel from CarApplication
    public CarView(String rename, CarController cc, DrawPanel drawPanel) {
        this.carC = cc;
        this.drawPanel = drawPanel;
        initComponents(rename);
    }


    // Set up layout, controls and event listener
    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X,Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(gasAmount, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
                gasAmount = (int) ((JSpinner)e.getSource()).getValue();
        });
        gasSpinner.addChangeListener(e -> {
            brakeAmount = (int) ((JSpinner)e.getSource()).getValue();
        });


        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(2,4));

        controlPanel.add(gasButton, 0);
        controlPanel.add(turboOnButton, 1);
        controlPanel.add(brakeButton, 2);
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);
        controlPanel.add(addCarButton, 6);
        controlPanel.add(removeCarButton, 7);
        controlPanel.setPreferredSize(new Dimension((X/2)+4, 200));
        this.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);

        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X/5-15,200));
        this.add(startButton);

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X/5-15,200));
        this.add(stopButton);

        // Connect each button to the corresponding Controller method
        gasButton.addActionListener(e -> {
            carC.gas(gasAmount);
        });

        leftButton.addActionListener(e -> {
            carC.turnLeft();
        });

        rightButton.addActionListener(e -> {
            carC.turnRight();
        });

        brakeButton.addActionListener(e -> {
           carC.brake(brakeAmount);
        });

        stopButton.addActionListener(e -> {
            carC.stopAllCars();
        });

        startButton.addActionListener(e -> {
            carC.startAllCars();
        });

        turboOnButton.addActionListener(e -> {
            carC.turboOn();
        });

        turboOffButton.addActionListener(e -> {
            carC.turboOff();
        });

        addCarButton.addActionListener(e -> {
            carC.addCar("Volvo240");
        });

        removeCarButton.addActionListener(e -> {
            carC.removeCar();
        });

        // Make the panel layout more compact
        this.pack();

        // Get the screen resolution
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // Centre the frame
        this.setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);
        // Make the frame visible
        this.setVisible(true);
        // Make sure the frame exits when "x" is pressed
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}