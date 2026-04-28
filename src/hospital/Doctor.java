package hospital;

import java.io.*;
import java.util.*;

public class Doctor extends Person {
    private static int counter = 200;

    private final String doctorId;
    private final String specialization;

    // One-to-Many: A doctor can have many patients
    // Using List because order matters and duplicates are tracked by identity
    private final List<Patient> patients = new ArrayList<>();

    // One-to-Many: A doctor can have many appointments
    // Using List because appointments are ordered and may share the same patient on different dates
    private final List<Appointment> appointments = new ArrayList<>();

    public Doctor(String firstName, String lastName, String phone, String specialization) throws Throwable {
        super(firstName, lastName, phone);
        if (specialization == null || specialization.trim().isEmpty())
            throw new InvalidPatientDataException("Specialization cannot be blank.");
        this.specialization = specialization;
        this.doctorId = "D" + (++counter);
    }

    // Package-private constructor for loading from file
    Doctor(String doctorId, String firstName, String lastName, String phone, String specialization) throws Throwable {
        super(firstName, lastName, phone);
        if (specialization == null || specialization.trim().isEmpty())
            throw new InvalidPatientDataException("Specialization cannot be blank.");
        this.specialization = specialization;
        this.doctorId = doctorId;
    }

    // --- Patient list operations ---
    public void addPatient(Patient patient) {
        if (patient == null)
            throw new InvalidPatientDataException("Patient cannot be null.");
        if (!patients.contains(patient))
            patients.add(patient);
    }

    public void removePatient(Patient patient) {
        patients.remove(patient);
    }

    public List<Patient> getPatients() {
        return patients;
    }

    // --- Appointment list operations ---
    public void addAppointment(Appointment appointment) {
        if (appointment == null)
            throw new AppointmentException("Appointment cannot be null.");
        appointments.add(appointment);
    }

    public void removeAppointment(Appointment appointment) {
        appointments.remove(appointment);
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public MedicalRecord diagnoseAndTreat(Patient patient, String diagnosis, String treatment) {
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


    public String toFileString() {
        return doctorId + "," + getFullName() + "," + getPhone() + "," + specialization;
    }

    public static void saveToFile(Doctor doctor) {
        try (FileWriter fw = new FileWriter("doctors.txt", true)) {
            fw.write(doctor.toFileString() + "\n");
        } catch (IOException e) {
            System.out.println("Error saving doctor: " + e.getMessage());
        }
    }

    public static List<Doctor> loadFromFile() {
        List<Doctor> doctors = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("doctors.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                String[] names = data[1].split(" ");
                Doctor d = new Doctor(data[0], names[0], names[1], data[2], data[3]);

                doctors.add(d);
            }

        } catch (Throwable e) {
            System.out.println("Error loading doctors: " + e.getMessage());
        }

        return doctors;
    }

    @Override
    public void displayInfo() {
        System.out.println("=== Doctor Info ===");
        System.out.println("ID             : " + doctorId);
        System.out.println("Name           : " + getFullName());
        System.out.println("Phone          : " + getPhone());
        System.out.println("Specialization : " + specialization);
        System.out.println("Patients       : " + patients.size());
        System.out.println("Appointments   : " + appointments.size());
    }
}