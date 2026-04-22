package hospital;

public class Main {
    public static void main(String[] args) throws Throwable {

        // Create a doctor
        Doctor doctor = new Doctor("Alice", "Smith", "0781234567", "Cardiology");

        // Create a patient
        Patient patient = new Patient("John", "Doe", "0789876543");

        // Assign doctor to patient
        patient.assignDoctor(doctor);

        // Display info
        doctor.displayInfo();
        patient.displayInfo();

        // Get assigned doctor
        Doctor assigned = patient.getAssignedDoctor();
        System.out.println("Assigned Doctor ID: " + assigned.getDoctorId());

        // Diagnose and treat
        MedicalRecord record = doctor.diagnoseAndTreat(patient, "Hypertension", "Beta blockers");
        record.displayRecord(); // fixed method name

        // Book an appointment
        Appointment appointment = new Appointment(patient, doctor, "2026-05-01");
        appointment.showAppointment();
    }
}