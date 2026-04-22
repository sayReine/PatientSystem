package hospital;

// Thrown when a medical record is incomplete
public class MedicalRecordException extends RuntimeException {
    public MedicalRecordException(String message) {
        super("Medical record error: " + message);
    }
}