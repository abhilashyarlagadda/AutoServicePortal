package exception;

/**
 * Custom checked exception thrown when a customer cannot be located.
 */
public class CustomerNotFoundException extends Exception {
    public CustomerNotFoundException(String message) {
        super(message);
    }
}
