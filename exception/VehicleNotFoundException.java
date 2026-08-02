package exception;

/**
 * Custom checked exception thrown when a vehicle cannot be located.
 */
public class VehicleNotFoundException extends Exception {
    public VehicleNotFoundException(String message) {
        super(message);
    }
}
