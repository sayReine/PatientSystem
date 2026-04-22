package hospital;

public class Doctor extends Person {
    private static int counter = 200;

    private final String doctorId;
    private final String specialization;

    public Doctor(String firstName, String lastName, String phone, String specialization) throws Throwable {
        super(firstName, lastName, phone, phone);
        if (specialization == null || specialization.trim().isEmpty())
            throw new InvalidPatientDataException("Specialization cannot be blank.");
        this.specialization = specialization;
        this.doctorId = "D" + (++counter);
    }

    public MedicalRecord diagnoseAndTreat(String patient, String diagnosis, String treatment) {
        if (patient == null)
            throw new MedicalRecordException("Patient cannot be null.");
        if (patient.getAssignedDoctor() == null || !patient.getAssignedDoctor().equals(this))
            throw new UnauthorizedActionException(
                    "Dr. " + getFullName() + " is not assigned to " + patient.getFullName() + ".");
        if (diagnosis == null || diagnosis.trim().isEmpty())
            throw new MedicalRecordException("Diagnosis cannot be blank.");
        if (treatment == null || treatment.trim().isEmpty())
            throw new MedicalRecordException("Treatment cannot be blank.");
        return new MedicalRecord(patient, this, diagnosis, treatment);
    }

    public String getDoctorId()       { return doctorId; }
    public String getSpecialization() { return specialization; }

    @Override
    public void displayInfo() {
        System.out.println("=== Doctor Info ===");
        System.out.println("ID             : " + doctorId);
        System.out.println("Name           : " + getFullName());
        System.out.println("Phone          : " + getPhone());
        System.out.println("Specialization : " + specialization);
    }

    public String getFullName() {
    }

    public String getPhone() {
    }
}