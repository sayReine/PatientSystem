package hospital;

import java.util.ArrayList;
import java.util.List;

public class Patient extends Person {
    private static int counter = 1000;

    private final String patientId;
    private Doctor assignedDoctor;

    // One-to-Many: A patient can have many medical records over time
    // Using List because records are ordered chronologically and duplicates are distinct entries
    private final List<MedicalRecord> medicalRecords = new ArrayList<>();

    public Patient(String firstName, String lastName, String phone) throws Throwable {
        super(firstName, lastName, phone);
        this.patientId = "P" + (++counter);
    }

    public void assignDoctor(Doctor doctor) {
        if (doctor == null)
            throw new InvalidPatientDataException("Doctor cannot be null.");
        this.assignedDoctor = doctor;
    }

    // --- Medical records operations ---
    public void addMedicalRecord(MedicalRecord record) {
        if (record == null)
            throw new MedicalRecordException("Record cannot be null.");
        medicalRecords.add(record);
    }

    public void removeMedicalRecord(MedicalRecord record) {
        medicalRecords.remove(record);
    }

    public List<MedicalRecord> getMedicalRecords() {
        return medicalRecords;
    }

    public Doctor getAssignedDoctor() { return assignedDoctor; }
    public String getPatientId()      { return patientId; }

    @Override
    public void displayInfo() {
        System.out.println("=== Patient Info ===");
        System.out.println("ID      : " + patientId);
        System.out.println("Name    : " + getFullName());
        System.out.println("Phone   : " + getPhone());
        System.out.println("Doctor  : " +
                (assignedDoctor != null ? assignedDoctor.getFullName() : "Not assigned"));
        System.out.println("Records : " + medicalRecords.size());
    }
}