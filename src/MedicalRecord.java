public class MedicalRecord {
    private Patient patient;
    private String diagnosis;
    private String treatment;

    public MedicalRecord(Patient patient, String diagnosis, String treatment) {
        this.patient = patient;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
    }

    public void displayRecord() {
        System.out.println("Medical Record for: " + patient.getFullName());
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Treatment: " + treatment);
    }
}