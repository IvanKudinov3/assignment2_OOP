void main() {
    // Instance of this class
    CarController cc = new CarController();
    cc.GetCars().add(new Saab95());
    cc.GetCars().add(new Volvo240());

    DrawPanel drawPanel = new DrawPanel(800, 800-240, cc.GetCars());

    cc.setListener(drawPanel);
    IO.println(drawPanel);
    CarView view = new CarView("CarSim 1.0", drawPanel);

    view.SetListener(cc);

    // Start a new view and send a reference to the controller
    IO.println(cc);

    cc.startTimer();
}
