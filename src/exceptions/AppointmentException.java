package exceptions;

/**
 * Thrown when an appointment cannot be scheduled.
 * Example: past date, null patient or doctor.
 */
public class AppointmentException extends HospitalException {
    public AppointmentException(String message) {
        super("Appointment error: " + message);
    }
}