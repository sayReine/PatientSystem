package hospital;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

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

    // Package-private constructor for loading from file
    Patient(String patientId, String firstName, String lastName, String phone) throws Throwable {
        super(firstName, lastName, phone);
        this.patientId = patientId;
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

    // Helper to get assigned doctor ID for file loading
    String getAssignedDoctorId() {
        return (assignedDoctor != null) ? assignedDoctor.getDoctorId() : "null";
    }

    public static List<Patient> loadFromFile() {
        List<Patient> patients = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("patients.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                String[] names = data[1].split(" ");
                Patient p = new Patient(data[0], names[0], names[1], data[2]);
                patients.add(p);
            }
        } catch (Throwable e) {
            System.out.println("Error loading patients: " + e.getMessage());
        }
        return patients;
    }

    public String toFileString() {
        String doctorId = (assignedDoctor != null) ? assignedDoctor.getDoctorId() : "null";
        return patientId + "," + getFullName() + "," + getPhone() + "," + doctorId;
    }

    public static void saveToFile(Patient patient) {
        try (FileWriter fw = new FileWriter("patients.txt", true)) {
            fw.write(patient.toFileString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving patient: " + e.getMessage());
        }
    }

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