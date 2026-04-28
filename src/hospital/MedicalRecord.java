package hospital;
import java.io.*;


public class MedicalRecord {
    private final Patient patient;
    private final Doctor  issuedBy;
    private final String  diagnosis;
    private final String  treatment;

    public MedicalRecord(Patient patient, Doctor issuedBy, String diagnosis, String treatment) {
        this.patient = patient;
        this.issuedBy = issuedBy;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
    }

    public String toFileString() {
        return patient.getPatientId() + "," + issuedBy.getDoctorId() + "," + diagnosis + "," + treatment;
    }

    public static void saveToFile(MedicalRecord record) {
        try (FileWriter fw = new FileWriter("records.txt", true)) {
            fw.write(record.toFileString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving record: " + e.getMessage());
        }
    }

    public void displayRecord() {
        System.out.println("=== Medical Record ===");
        System.out.println("Patient   : " + patient.getFullName() + " (" + patient.getPatientId() + ")");
        System.out.println("Doctor    : Dr. " + issuedBy.getFullName() + " [" + issuedBy.getSpecialization() + "]");
        System.out.println("Diagnosis : " + diagnosis);
        System.out.println("Treatment : " + treatment);
    }
}