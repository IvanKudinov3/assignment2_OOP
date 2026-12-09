public class CarFactory {

    public Car createCar(String model) {
        return switch (model) {
            case "Volvo240" -> new Volvo240();
            case "Saab95" -> new Saab95();
            default -> throw new IllegalArgumentException("Unknown type");
        };
    }
}
