import hospital.Appointment;
import hospital.Doctor;
import hospital.MedicalRecord;

public class Main {
    public static <Patient> void main(String[] args) {

        // ── 1. HAPPY PATH ────────────────────────────────────────────────
        System.out.println("--- [1] Normal flow ---");
        try {
            Doctor drKamana = new Doctor("Jean", "Kamana", "0790000001", "General Medicine");
            Patient alice    = new Patient("Alice", "Smith", "0780000000");
            alice.assignDoctor(drKamana);

            alice.displayInfo();
            System.out.println();
            drKamana.displayInfo();
            System.out.println();

            Appointment appt = new Appointment("alice", drKamana, "2026-12-15");
            appt.showAppointment();
            System.out.println();

            MedicalRecord record = drKamana.diagnoseAndTreat("alice", "Influenza", "Rest + Paracetamol");
            record.displayRecord();

        } catch (HospitalException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // ── 2. INVALID PHONE ─────────────────────────────────────────────
        System.out.println("\n--- [2] Invalid phone number ---");
        try {
            new Patient("Bob", "Mugisha", "not-a-phone");
        } catch (HospitalException e) {
            System.out.println("Caught " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // ── 3. BLANK SPECIALIZATION ──────────────────────────────────────
        System.out.println("\n--- [3] Blank doctor specialization ---");
        try {
            new Doctor("Paul", "Nzeyimana", "0788000002", "");
        } catch (HospitalException e) {
            System.out.println("Caught " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // ── 4. WRONG DOCTOR DIAGNOSING ───────────────────────────────────
        System.out.println("\n--- [4] Wrong doctor tries to diagnose ---");
        try {
            Doctor  drA     = new Doctor("Amina", "Uwase", "0791000004", "Cardiology");
            Doctor  drB     = new Doctor("Ethan", "Hunt",  "0792000005", "Surgery");
            Patient patient = new Patient("Carol", "Brown", "0782000000");
            patient.assignDoctor(drA);
            drB.diagnoseAndTreat(patient, "Heart issue", "Monitor");
        } catch (HospitalException e) {
            System.out.println("Caught " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // ── 5. APPOINTMENT WITHOUT ASSIGNMENT ────────────────────────────
        System.out.println("\n--- [5] Appointment before assigning a doctor ---");
        try {
            Doctor  drC        = new Doctor("Lena", "Ndoli", "0793000006", "Neurology");
            Patient unassigned = new Patient("Dave", "Mugabo", "0783000000");
            new Appointment(unassigned, drC, "2026-12-20");
        } catch (HospitalException e) {
            System.out.println("Caught " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // ── 6. BLANK DIAGNOSIS ───────────────────────────────────────────
        System.out.println("\n--- [6] Doctor submits blank diagnosis ---");
        try {
            Doctor  drD     = new Doctor("Mark", "Bizimana", "0794000007", "Dermatology");
            Patient patient = new Patient("Eve", "Kayitesi", "0784000000");
            patient.assignDoctor(drD);
            drD.diagnoseAndTreat(patient, "", "Cream");
        } catch (HospitalException e) {
            System.out.println("Caught " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("\n--- All scenarios done ---");
    }
}