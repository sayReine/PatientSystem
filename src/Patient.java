import exceptions.InvalidPatientDataException;


public class Patient extends Person {
    private static int counter = 1000;

    private final String patientId;   // auto-generated, e.g. "P1001"
    private Doctor assignedDoctor;    // assigned by the system, not the patient

    public Patient(String firstName, String lastName, String phone) {
        super(firstName, lastName, phone);
        this.patientId = "P" + (++counter);
    }

    // --- Doctor assignment (done by the system / receptionist) ---

    public void assignDoctor(Doctor doctor) throws InvalidPatientDataException {
        if (doctor == null) {
            throw new InvalidPatientDataException("Cannot assign a null doctor to patient.");
        }
        this.assignedDoctor = doctor;
    }

    public Doctor getAssignedDoctor() {
        return assignedDoctor;
    }

    public String getPatientId() {
        return patientId;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Patient Info ===");
        System.out.println("ID        : " + patientId);
        System.out.println("Name      : " + getFullName());
        System.out.println("Phone     : " + getPhone());
        System.out.println("Doctor    : " +
                (assignedDoctor != null ? assignedDoctor.getFullName() : "Not yet assigned"));
    }
}