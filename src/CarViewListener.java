public interface CarViewListener {
    void gas(int gasAmount);
    void turnLeft();
    void turnRight();
    void brake(double brakeAmount);
    void startEngine();
    void stopEngine();
    void turboOff();
    void turboOn();
    void createVolvo();
    void createSaab();
    void removeCar();
}
