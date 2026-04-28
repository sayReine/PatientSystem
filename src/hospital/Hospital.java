package hospital;
import java.io.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Hospital {

    // Key-Value: Look up a Doctor instantly by their ID
    // Using Map because doctorId is a unique key — O(1) retrieval
    private final Map<String, Doctor> doctors = new HashMap<>();

    // Key-Value: Look up a Patient instantly by their ID
    // Using Map because patientId is a unique key — O(1) retrieval
    private final Map<String, Patient> patients = new HashMap<>();

    // Unique Relationship: Track all specializations offered by the hospital
    // Using Set because specializations must be unique — no duplicates allowed
    private final Set<String> specializations = new HashSet<>();

    // --- Doctor operations ---
    public void addDoctor(Doctor doctor) {
        if (doctor == null)
            throw new InvalidPatientDataException("Doctor cannot be null.");
        doctors.put(doctor.getDoctorId(), doctor);
        specializations.add(doctor.getSpecialization()); // automatically unique via Set
    }

    public Doctor getDoctorById(String id) {
        return doctors.get(id);
    }

    public void removeDoctor(String id) {
        doctors.remove(id);
    }

    public Map<String, Doctor> getAllDoctors() {
        return doctors;
    }

    // --- Patient operations ---
    public void addPatient(Patient patient) {
        if (patient == null)
            throw new InvalidPatientDataException("Patient cannot be null.");
        patients.put(patient.getPatientId(), patient);
    }

    public Patient getPatientById(String id) {
        return patients.get(id);
    }

    public void removePatient(String id) {
        patients.remove(id);
    }

    public Map<String, Patient> getAllPatients() {
        return patients;
    }

    // --- Specializations ---
    public Set<String> getSpecializations() {
        return specializations;
    }


    public void saveDoctorsToFile() {
        try (FileWriter fw = new FileWriter("doctors.txt")) {
            for (Doctor d : doctors.values()) {
                fw.write(
                        d.getDoctorId() + "," +
                                d.getFullName() + "," +
                                d.getPhone() + "," +
                                d.getSpecialization() + "\n"
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving doctors: " + e.getMessage());
        }
    }

    public void displayHospitalSummary() {
        System.out.println("=== Hospital Summary ===");
        System.out.println("Doctors         : " + doctors.size());
        System.out.println("Patients        : " + patients.size());
        System.out.println("Specializations : " + specializations);
    }

    public void loadAllData() {
        // Load doctors first
        java.util.List<Doctor> loadedDoctors = Doctor.loadFromFile();
        for (Doctor d : loadedDoctors) {
            doctors.put(d.getDoctorId(), d);
            specializations.add(d.getSpecialization());
        }

        // Load patients and link to doctors
        java.util.List<Patient> loadedPatients = Patient.loadFromFile();
        for (Patient p : loadedPatients) {
            patients.put(p.getPatientId(), p);
            // Link to assigned doctor if any
            String doctorId = p.getAssignedDoctorId();
            if (doctorId != null && !doctorId.equals("null")) {
                Doctor doc = doctors.get(doctorId);
                if (doc != null) {
                    p.assignDoctor(doc);
                    doc.addPatient(p);
                }
            }
        }
    }

    public void saveAllData() {
        saveDoctorsToFile();
        savePatientsToFile();
    }

    public void savePatientsToFile() {
        try (FileWriter fw = new FileWriter("patients.txt")) {
            for (Patient p : patients.values()) {
                fw.write(p.toFileString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving patients: " + e.getMessage());
        }
    }

    void displayPatientsFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("patients.txt"))) {

            String line;

            System.out.println("=== PATIENT LIST (FROM FILE) ===");

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String patientId = data[0];
                String name = data[1];

                System.out.println(patientId + " - " + name);
            }

        } catch (IOException e) {
            System.out.println("Error reading patients file: " + e.getMessage());
        }
    }
}