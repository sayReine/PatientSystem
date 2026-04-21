package exceptions;

/**
 * Thrown when an action violates a business rule or role restriction.
 * Example: a doctor diagnosing a patient not assigned to them.
 */
public class UnauthorizedActionException extends HospitalException {
    public UnauthorizedActionException(String message) {
        super("Unauthorized action: " + message);
    }
}