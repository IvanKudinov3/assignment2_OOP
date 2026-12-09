// Car creation so the Model does not need to call specific car constructor
public class CarFactory {

    // Returns a common car type so callers can work with all subclasses
    public Car createCar(String model) {
        return switch (model) {
            case "Volvo240" -> new Volvo240();
            case "Saab95" -> new Saab95();
            // Rejects model names that this factory does not support
            default -> throw new IllegalArgumentException("Unknown type");
        };
    }
}
