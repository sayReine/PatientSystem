package exceptions;

/**
 * Thrown when a medical record cannot be created or is incomplete.
 * Example: missing diagnosis or treatment from doctor.
 */
public class MedicalRecordException extends HospitalException {
    public MedicalRecordException(String message) {
        super("Medical record error: " + message);
    }
}