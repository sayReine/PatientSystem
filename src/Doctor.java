import exceptions.InvalidPatientDataException;
import exceptions.MedicalRecordException;
import exceptions.UnauthorizedActionException;

/**
 * Represents a doctor. The doctor — not anyone else — provides
 * diagnosis and treatment for their assigned patients.
 */
public class Doctor extends Person {
    private static int counter = 200;

    private final String doctorId;        // auto-generated, e.g. "D201"
    private final String specialization;

    public Doctor(String firstName, String lastName, String phone, String specialization) {
        super(firstName, lastName, phone);
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new InvalidPatientDataException("Doctor specialization cannot be blank.");
        }
        this.specialization = specialization;
        this.doctorId = "D" + (++counter);
    }

    /**
     * The doctor diagnoses and prescribes treatment for a patient.
     * Business rule: the patient must be assigned to this doctor.
     */
    public MedicalRecord diagnoseAndTreat(Patient patient, String diagnosis, String treatment) {
        if (patient == null) {
            throw new MedicalRecordException("Patient reference is null.");
        }
        if (patient.getAssignedDoctor() == null || !patient.getAssignedDoctor().equals(this)) {
            throw new UnauthorizedActionException(
                    "Dr. " + getFullName() + " is not assigned to patient " +
                            patient.getFullName() + " (ID: " + patient.getPatientId() + ").");
        }
        if (diagnosis == null || diagnosis.trim().isEmpty()) {
            throw new MedicalRecordException("Diagnosis cannot be blank.");
        }
        if (treatment == null || treatment.trim().isEmpty()) {
            throw new MedicalRecordException("Treatment plan cannot be blank.");
        }
        return new MedicalRecord(patient, this, diagnosis, treatment);
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Doctor Info ===");
        System.out.println("ID             : " + doctorId);
        System.out.println("Name           : " + getFullName());
        System.out.println("Phone          : " + getPhone());
        System.out.println("Specialization : " + specialization);
    }
}