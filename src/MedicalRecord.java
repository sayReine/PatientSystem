import java.time.LocalDate;

/**
 * Immutable record of a diagnosis and treatment issued by a doctor.
 * Created only through Doctor#diagnoseAndTreat() to enforce the business rule
 * that only the assigned doctor may fill in clinical details.
 */
public class MedicalRecord {
    private final Patient patient;
    private final Doctor issuedBy;
    private final String diagnosis;
    private final String treatment;
    private final LocalDate recordDate;

    // Package-visible: only Doctor should call this constructor.
    MedicalRecord(Patient patient, Doctor issuedBy, String diagnosis, String treatment) {
        this.patient    = patient;
        this.issuedBy   = issuedBy;
        this.diagnosis  = diagnosis;
        this.treatment  = treatment;
        this.recordDate = LocalDate.now();
    }

    public void displayRecord() {
        System.out.println("=== Medical Record ===");
        System.out.println("Patient   : " + patient.getFullName() + " (" + patient.getPatientId() + ")");
        System.out.println("Doctor    : Dr. " + issuedBy.getFullName() + " [" + issuedBy.getSpecialization() + "]");
        System.out.println("Date      : " + recordDate);
        System.out.println("Diagnosis : " + diagnosis);
        System.out.println("Treatment : " + treatment);
    }
}