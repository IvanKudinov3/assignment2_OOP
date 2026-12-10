void main() {
    // Instance of this class
    CarController cc = new CarController();
    DrawPanel drawPanel = new DrawPanel(800, 800-240, cc.GetCars());

    cc.setUpdateListener(drawPanel);
    CarView view = new CarView("CarSim 1.0", drawPanel);

    view.SetListener(cc);
    cc.startTimer();
}
