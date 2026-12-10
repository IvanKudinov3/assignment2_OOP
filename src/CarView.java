import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * This class represents the full view of the MVC pattern of your car simulator.
 * It initializes with being center on the screen and attaching its controller in its state.
 * It communicates with the Controller by calling its methods when an action fires in
 * its components.
 * TODO: Write more actionListeners and wire the rest of the buttons
 **/

public class CarView extends JFrame {
    public static final int X = 800;
    public static final int Y = 800;

    private CarViewListener listener; // listener is notified whenever a button is clicked and acts
    private final DrawPanel drawPanel;


    private final JPanel controlPanel = new JPanel();

    private final JPanel gasPanel = new JPanel();
    private JSpinner gasSpinner;
    private int gasAmount = 50;
    private final JLabel gasLabel = new JLabel("Amount of gas");
    private int brakeAmount = 50;

    private final JButton gasButton = new JButton("Gas");
    private final JButton brakeButton = new JButton("Brake");
    private final JButton leftButton = new JButton("← Turn left ←");
    private final JButton rightButton = new JButton("→ Turn right →");
    private final JButton turboOnButton = new JButton("Saab Turbo on");
    private final JButton turboOffButton = new JButton("Saab Turbo off");

    private final JButton startButton = new JButton("Start all cars");
    JButton stopButton = new JButton("Stop all cars");

    private final JButton createVolvo = new JButton("Create a volvo");
    private final JButton createSaab = new JButton("Create a Saab");
    private final JButton removeCar = new JButton("Remove Volvo");

    // Constructor
    public CarView(String framename, DrawPanel drawP) {//CarView depends on the controller - should not be
    //The drawPanel is now initialised in Application
        this.drawPanel = drawP;
        initComponents(framename);
    }

    public void SetListener(CarViewListener listener){
        this.listener = listener;
    }


    // Sets everything in place and fits everything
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
        controlPanel.add(createSaab, 6);
        controlPanel.add(createVolvo, 7);
        controlPanel.add(removeCar, 8);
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

        // This actionListener is for the gas button only
        // TODO: Create more for each component as necessary
        gasButton.addActionListener(e -> {
            listener.gas(gasAmount);
        });

        leftButton.addActionListener(e -> {
            listener.turnLeft();
        });

        rightButton.addActionListener(e -> {
            listener.turnRight();
        });

        brakeButton.addActionListener(e -> {
            listener.brake(brakeAmount);
        });

        startButton.addActionListener(e -> {
            listener.startEngine();
        });

        stopButton.addActionListener(e ->{
            listener.stopEngine();
        });

        turboOffButton.addActionListener(e ->{
            listener.turboOff();
        });

        turboOnButton.addActionListener(e ->{
            listener.turboOn();
        });

        createSaab.addActionListener(e ->{
            listener.createSaab();
        });

        createVolvo.addActionListener(e ->{
            listener.createVolvo();
        });

        removeCar.addActionListener(e ->{
            listener.removeCar();
        });

        // Make the panel layout more compact
        this.pack();

        // Get the screen resolution
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // Center the frame
        this.setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);
        // Make the frame visible
        this.setVisible(true);
        // Make sure the frame exits when "x" is pressed
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }



}