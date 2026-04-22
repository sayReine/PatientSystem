package hospital;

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

    public void displayHospitalSummary() {
        System.out.println("=== Hospital Summary ===");
        System.out.println("Doctors         : " + doctors.size());
        System.out.println("Patients        : " + patients.size());
        System.out.println("Specializations : " + specializations);
    }
}