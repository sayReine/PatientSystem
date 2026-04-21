import exceptions.*;

/**
 * Demonstrates the hospital system with:
 *  - Normal happy-path execution
 *  - Multiple real-world exception scenarios, each caught and explained
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     HOSPITAL MANAGEMENT SYSTEM DEMO      ║");
        System.out.println("╚══════════════════════════════════════════╝\n");

        // ── 1. HAPPY PATH ────────────────────────────────────────────────
        System.out.println("▶ [1] Normal registration and appointment flow\n");

        try {
            // Create doctor (ID auto-generated — no manual ID needed)
            Doctor drKamana = new Doctor("Jean", "Kamana", "0790000001", "General Medicine");

            // Create patient (ID auto-generated — no manual ID needed)
            Patient alice = new Patient("Alice", "Smith", "0780000000");

            // System assigns the patient to a doctor
            alice.assignDoctor(drKamana);

            // Display info (polymorphism)
            alice.displayInfo();
            System.out.println();
            drKamana.displayInfo();
            System.out.println();

            // Schedule appointment — date must be in the future
            Appointment appt = new Appointment(alice, drKamana, "2026-12-15");
            appt.showAppointment();
            System.out.println();

            // Doctor provides diagnosis and treatment
            MedicalRecord record = drKamana.diagnoseAndTreat(alice, "Influenza", "Rest + Paracetamol 500mg");
            record.displayRecord();

        } catch (HospitalException e) {
            System.out.println("❌ Unexpected error: " + e.getMessage());
        }

        // ── 2. INVALID PHONE NUMBER ──────────────────────────────────────
        System.out.println("\n──────────────────────────────────────────");
        System.out.println("▶ [2] Patient with invalid phone number\n");

        try {
            Patient badPhone = new Patient("Bob", "Mugisha", "abc-not-a-phone");
            System.out.println("Created: " + badPhone.getFullName()); // should not reach here
        } catch (HospitalException e) {
            System.out.println("✅ Caught (" + e.getClass().getSimpleName() + "): " + e.getMessage());
        }

        // ── 3. BLANK DOCTOR SPECIALIZATION ───────────────────────────────
        System.out.println("\n──────────────────────────────────────────");
        System.out.println("▶ [3] Doctor with blank specialization\n");

        try {
            Doctor noSpec = new Doctor("Paul", "Nzeyimana", "0788000002", "   ");
            System.out.println("Created: " + noSpec.getFullName()); // should not reach here
        } catch (HospitalException e) {
            System.out.println("✅ Caught (" + e.getClass().getSimpleName() + "): " + e.getMessage());
        }

        // ── 4. APPOINTMENT WITH PAST DATE ─────────────────────────────────
        System.out.println("\n──────────────────────────────────────────");
        System.out.println("▶ [4] Appointment scheduled in the past\n");

        try {
            Doctor drMugo = new Doctor("Grace", "Mugo", "0799000003", "Pediatrics");
            Patient child  = new Patient("Tom", "Lee", "0781000000");
            child.assignDoctor(drMugo);

            Appointment pastAppt = new Appointment(child, drMugo, "2020-01-01");
            pastAppt.showAppointment(); // should not reach here
        } catch (AppointmentException e) {
            System.out.println("✅ Caught (AppointmentException): " + e.getMessage());
        }

        // ── 5. APPOINTMENT WITH WRONG DATE FORMAT ────────────────────────
        System.out.println("\n──────────────────────────────────────────");
        System.out.println("▶ [5] Appointment with wrong date format\n");

        try {
            Doctor drMugo = new Doctor("Grace", "Mugo", "0799000003", "Pediatrics");
            Patient child  = new Patient("Tom", "Lee", "0781000000");
            child.assignDoctor(drMugo);

            Appointment badDate = new Appointment(child, drMugo, "15/12/2026"); // wrong format
            badDate.showAppointment();
        } catch (AppointmentException | InvalidPatientDataException e) {
            System.out.println("✅ Caught (AppointmentException): " + e.getMessage());
        }

        // ── 6. DOCTOR NOT ASSIGNED TO PATIENT ────────────────────────────
        System.out.println("\n──────────────────────────────────────────");
        System.out.println("▶ [6] Doctor tries to diagnose unassigned patient\n");

        try {
            Doctor drA = new Doctor("Amina", "Uwase", "0791000004", "Cardiology");
            Doctor drB = new Doctor("Ethan", "Hunt",  "0792000005", "Surgery");
            Patient patient = new Patient("Carol", "Brown", "0782000000");

            patient.assignDoctor(drA); // assigned to drA

            // drB tries to diagnose — should be rejected
            MedicalRecord record = drB.diagnoseAndTreat(patient, "Heart issue", "Monitor");
            record.displayRecord();
        } catch (UnauthorizedActionException e) {
            System.out.println("✅ Caught (UnauthorizedActionException): " + e.getMessage());
        }

        // ── 7. APPOINTMENT WITHOUT ASSIGNMENT ────────────────────────────
        System.out.println("\n──────────────────────────────────────────");
        System.out.println("▶ [7] Appointment before doctor is assigned\n");

        try {
            Doctor drC = new Doctor("Lena", "Ndoli", "0793000006", "Neurology");
            Patient unassigned = new Patient("Dave", "Mugabo", "0783000000");
            // No assignDoctor() call — system should refuse

            Appointment appt = new Appointment(unassigned, drC, "2026-12-20");
            appt.showAppointment();
        } catch (AppointmentException e) {
            System.out.println("✅ Caught (AppointmentException): " + e.getMessage());
        }

        // ── 8. BLANK DIAGNOSIS ───────────────────────────────────────────
        System.out.println("\n──────────────────────────────────────────");
        System.out.println("▶ [8] Doctor submits blank diagnosis\n");

        try {
            Doctor drD = new Doctor("Mark", "Bizimana", "0794000007", "Dermatology");
            Patient patient = new Patient("Eve", "Kayitesi", "0784000000");
            patient.assignDoctor(drD);

            MedicalRecord record = drD.diagnoseAndTreat(patient, "", "Cream");
            record.displayRecord();
        } catch (MedicalRecordException e) {
            System.out.println("✅ Caught (MedicalRecordException): " + e.getMessage());
        }

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║        ALL SCENARIOS COMPLETED ✓          ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}