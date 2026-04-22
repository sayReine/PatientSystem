package hospital;

public class Patient extends Person {
    private static int counter = 1000;

    private final String patientId;
    private Doctor assignedDoctor;

    public Patient(String firstName, String lastName, String phone) throws Throwable {
        super(firstName, lastName, phone); // fixed — was passing phone twice
        this.patientId = "P" + (++counter);
    }

    public void assignDoctor(Doctor doctor) {
        if (doctor == null)
            throw new InvalidPatientDataException("Doctor cannot be null.");
        this.assignedDoctor = doctor;
    }

    public Doctor getAssignedDoctor() { return assignedDoctor; }
    public String  getPatientId()     { return patientId; }

    @Override
    public void displayInfo() {
        System.out.println("=== Patient Info ===");
        System.out.println("ID     : " + patientId);
        System.out.println("Name   : " + getFullName());
        System.out.println("Phone  : " + getPhone());
        System.out.println("Doctor : " +
                (assignedDoctor != null ? assignedDoctor.getFullName() : "Not assigned"));
    }
}