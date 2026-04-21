import exceptions.AppointmentException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Represents a scheduled appointment between a patient and their assigned doctor.
 */
public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDate date;

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Appointment(Patient patient, Doctor doctor, String dateStr) {
        if (patient == null) {
            throw new AppointmentException("Patient cannot be null.");
        }
        if (doctor == null) {
            throw new AppointmentException("Doctor cannot be null.");
        }

        // Enforce: patient must be assigned to this specific doctor
        if (patient.getAssignedDoctor() == null || !patient.getAssignedDoctor().equals(doctor)) {
            throw new AppointmentException(
                "Patient " + patient.getFullName() +
                " is not assigned to Dr. " + doctor.getFullName() +
                ". Assign the patient first.");
        }

        this.date = parseAndValidateDate(dateStr);
        this.patient = patient;
        this.doctor = doctor;
    }

    private LocalDate parseAndValidateDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            throw new AppointmentException("Appointment date cannot be blank.");
        }
        try {
            LocalDate parsed = LocalDate.parse(dateStr.trim(), FMT);
            if (parsed.isBefore(LocalDate.now())) {
                throw new AppointmentException(
                    "Appointment date '" + dateStr + "' is in the past. Please choose a future date.");
            }
            return parsed;
        } catch (DateTimeParseException e) {
            throw new AppointmentException(
                "Invalid date format '" + dateStr + "'. Expected format: yyyy-MM-dd.");
        }
    }

    public void showAppointment() {
        System.out.println("=== Appointment ===");
        System.out.println("Patient : " + patient.getFullName() + " (" + patient.getPatientId() + ")");
        System.out.println("Doctor  : Dr. " + doctor.getFullName() + " [" + doctor.getSpecialization() + "]");
        System.out.println("Date    : " + date.format(FMT));
    }
}