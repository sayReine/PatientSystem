package hospital;
import java.io.*;

public class Appointment {
    private final Patient patient;
    private final Doctor  doctor;
    private final String  date;

    public Appointment(Patient patient, Doctor doctor, String date) { // fixed: String → Patient
        if (patient == null)
            throw new AppointmentException("Patient cannot be null.");
        if (doctor == null)
            throw new AppointmentException("Doctor cannot be null.");
        if (patient.getAssignedDoctor() == null || !patient.getAssignedDoctor().equals(doctor))
            throw new AppointmentException(
                    patient.getFullName() + " is not assigned to Dr. " + doctor.getFullName() + ".");
        if (date == null || date.trim().isEmpty())
            throw new AppointmentException("Date cannot be blank.");

        this.patient = patient;
        this.doctor  = doctor;
        this.date    = date;
    }

    public String toFileString() {
        return patient.getPatientId() + "," + doctor.getDoctorId() + "," + date;
    }

    public static void saveToFile(Appointment appt) {
        try (FileWriter fw = new FileWriter("appointments.txt", true)) {
            fw.write(
                    appt.getPatient().getPatientId() + "," +
                            appt.getDoctor().getDoctorId() + "," +
                            appt.getDate() + "\n"
            );
        } catch (IOException e) {
            System.out.println("Error saving appointment: " + e.getMessage());
        }
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor()   { return doctor; }
    public String getDate()     { return date; }

    public void showAppointment() {
        System.out.println("=== Appointment ===");
        System.out.println("Patient : " + patient.getFullName() + " (" + patient.getPatientId() + ")");
        System.out.println("Doctor  : Dr. " + doctor.getFullName() + " [" + doctor.getSpecialization() + "]");
        System.out.println("Date    : " + date);
    }
}