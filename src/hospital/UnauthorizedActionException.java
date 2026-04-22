package hospital;

// Thrown when a doctor tries to act on a patient not assigned to them
public class UnauthorizedActionException extends RuntimeException {
    public UnauthorizedActionException(String message) {
        super("Unauthorized: " + message);
    }

    // Base exception for all hospital errors (unchecked)
    public static class HospitalException extends RuntimeException {
        public HospitalException(String message) {
            super(message);
        }
    }
}