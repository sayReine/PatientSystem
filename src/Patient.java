public class Patient extends Person {
    private String patientId;
    private String disease;

    public Patient(String id, String firstName, String lastName, String phone,
                   String patientId, String disease) {
        super(id, firstName, lastName, phone);
        this.patientId = patientId;
        this.disease = disease;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient: " + getFullName());
        System.out.println("Patient ID: " + patientId);
        System.out.println("Disease: " + disease);
    }
}