package hospital;

// Thrown when an appointment cannot be scheduled
public class AppointmentException extends RuntimeException {
    public AppointmentException(String message) {
        super("Appointment error: " + message);
    }
}