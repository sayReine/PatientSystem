package hospital;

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

    public void showAppointment() {
        System.out.println("=== Appointment ===");
        System.out.println("Patient : " + patient.getFullName() + " (" + patient.getPatientId() + ")");
        System.out.println("Doctor  : Dr. " + doctor.getFullName() + " [" + doctor.getSpecialization() + "]");
        System.out.println("Date    : " + date);
    }
}