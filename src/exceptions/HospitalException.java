package exceptions;

/**
 * Base exception for all hospital system errors.
 * Serves as the root of the custom exception hierarchy.
 */
public class HospitalException extends RuntimeException {
    public HospitalException(String message) {
        super(message);
    }

    public HospitalException(String message, Throwable cause) {
        super(message, cause);
    }
}