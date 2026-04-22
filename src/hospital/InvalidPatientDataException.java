package hospital;

// Thrown when patient or doctor data is invalid (blank name, bad phone, etc.)
public class InvalidPatientDataException extends RuntimeException {
    public InvalidPatientDataException(String message) {
        super("Invalid data: " + message);
    }
}