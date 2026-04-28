package hospital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner  sc       = new Scanner(System.in);
        Hospital hospital = new Hospital();

        // ── 1. Load all persisted data ───────────────────────────────── //
        hospital.loadAllData();

        // ── 2. If no doctors exist yet, seed some defaults ───────────── //
        if (hospital.getAllDoctors().isEmpty()) {
            try {
                Doctor d1 = new Doctor("Alice",  "Mugisha",  "0781000001", "Cardiology");
                Doctor d2 = new Doctor("Robert", "Nkurunzi", "0781000002", "General Medicine");
                Doctor d3 = new Doctor("Grace",  "Uwimana",  "0781000003", "Pediatrics");
                hospital.addDoctor(d1);
                hospital.addDoctor(d2);
                hospital.addDoctor(d3);
                hospital.saveAllData();
                System.out.println("[i] Default doctors loaded and saved.\n");
            } catch (Throwable _t) {
                System.out.println("[!] Could not seed doctors: " + _t.getMessage());
            }
        }

        // ── 3. Show the patient list so the user knows available IDs ─── //
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║   HOSPITAL MANAGEMENT SYSTEM ║");
        System.out.println("╚══════════════════════════════╝");

        System.out.println("\n=== REGISTERED PATIENTS ===");
        hospital.displayPatientsFromFile();

        // ── 4. Top-level menu: Register or Login ─────────────────────── //
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Login as existing patient");
        System.out.println("2. Register as a new patient");
        System.out.println("3. Exit");
        System.out.print("Choice: ");

        int topChoice = readInt(sc);

        switch (topChoice) {

            // ─────────────────────────────────────────────────────────── //
            case 1 -> {
                // ── LOGIN ──────────────────────────────────────────── //
                System.out.print("\nEnter your Patient ID (e.g. P1001): ");
                String input = sc.nextLine().trim();

                // Accept either "P1001" or "P1001 - John Doe" (copy-paste from the list)
                String patientId = input.split(" - ")[0].trim();
                Patient patient  = hospital.getPatientById(patientId);

                if (patient == null) {
                    System.out.println("[X] Patient ID '" + patientId + "' not found.");
                    break;
                }

                System.out.println("[OK] Welcome, " + patient.getFullName() + "!\n");
                runPatientMenu(sc, hospital, patient);
            }

            // ─────────────────────────────────────────────────────────── //
            case 2 -> {
                // ── REGISTER ───────────────────────────────────────── //
                System.out.println("\n=== REGISTER NEW PATIENT ===");

                System.out.print("First name : ");
                String firstName = sc.nextLine().trim();

                System.out.print("Last name  : ");
                String lastName = sc.nextLine().trim();

                System.out.print("Phone (7-15 digits, optional +): ");
                String phone = sc.nextLine().trim();

                try {
                    Patient newPatient = new Patient(firstName, lastName, phone);
                    hospital.addPatient(newPatient);
                    hospital.saveAllData();
                    System.out.println("[OK] Registered! Your Patient ID is: "
                            + newPatient.getPatientId());
                    System.out.println("     Please restart the app and log in.");
                } catch (Throwable e) {
                    System.out.println("[X] Registration failed: " + e.getMessage());
                }
            }

            // ─────────────────────────────────────────────────────────── //
            case 3 -> System.out.println("Goodbye!");

            default  -> System.out.println("[X] Invalid choice.");
        }

        sc.close();
    }

    // ═══════════════════════════════════════════════════════════════════ //
    //  Patient session menu
    // ═══════════════════════════════════════════════════════════════════ //
    private static void runPatientMenu(Scanner sc, Hospital hospital, Patient patient) {

        int choice;

        do {
            System.out.println("┌─────────────────────────────┐");
            System.out.println("│  1. View my appointments    │");
            System.out.println("│  2. Book an appointment     │");
            System.out.println("│  3. View my medical records │");
            System.out.println("│  4. Exit                    │");
            System.out.println("└─────────────────────────────┘");
            System.out.print("Choice: ");

            choice = readInt(sc);

            switch (choice) {

                // ── VIEW APPOINTMENTS ──────────────────────────────── //
                case 1 -> {
                    System.out.println("\n=== Your Appointments ===");
                    boolean found = false;
                    for (Doctor d : hospital.getAllDoctors().values()) {
                        for (Appointment a : d.getAppointments()) {
                            if (a.getPatient().equals(patient)) {
                                a.showAppointment();
                                found = true;
                            }
                        }
                    }
                    if (!found) System.out.println("  No appointments found.");
                    System.out.println();
                }

                // ── BOOK APPOINTMENT ──────────────────────────────── //
                case 2 -> {
                    System.out.println("\n=== Book Appointment ===");
                    System.out.println("Available Doctors:");
                    for (Doctor d : hospital.getAllDoctors().values()) {
                        System.out.printf("  %-6s  Dr. %-20s  (%s)%n",
                                d.getDoctorId(), d.getFullName(), d.getSpecialization());
                    }

                    System.out.print("\nEnter Doctor ID: ");
                    String doctorId = sc.nextLine().trim();
                    Doctor doctor   = hospital.getDoctorById(doctorId);

                    if (doctor == null) {
                        System.out.println("[X] Doctor ID '" + doctorId + "' not found.\n");
                        break;
                    }

                    // Switch doctor if already assigned to someone else
                    if (patient.getAssignedDoctor() == null) {
                        patient.assignDoctor(doctor);
                        doctor.addPatient(patient);
                        hospital.saveAllData();   // persist new assignment
                    } else if (!patient.getAssignedDoctor().equals(doctor)) {
                        System.out.println("[!] You are already assigned to Dr. "
                                + patient.getAssignedDoctor().getFullName()
                                + ". Appointments can only be booked with your assigned doctor.");
                        break;
                    }

                    System.out.print("Appointment date (YYYY-MM-DD): ");
                    String date = sc.nextLine().trim();

                    if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                        System.out.println("[X] Invalid date format. Use YYYY-MM-DD.\n");
                        break;
                    }

                    try {
                        Appointment appt = new Appointment(patient, doctor, date);
                        doctor.addAppointment(appt);
                        Appointment.saveToFile(appt);   // append to appointments.txt
                        hospital.saveAllData();          // refresh doctor/patient files
                        System.out.println("[OK] Appointment booked for "
                                + patient.getFullName() + " with Dr. "
                                + doctor.getFullName() + " on " + date + ".\n");
                    } catch (AppointmentException e) {
                        System.out.println("[X] " + e.getMessage() + "\n");
                    }
                }

                // ── VIEW MEDICAL RECORDS ──────────────────────────── //
                case 3 -> {
                    System.out.println("\n=== Your Medical Records ===");
                    if (patient.getMedicalRecords().isEmpty()) {
                        System.out.println("  No medical records found.");
                    } else {
                        patient.getMedicalRecords().forEach(MedicalRecord::displayRecord);
                    }
                    System.out.println();
                }

                case 4 -> System.out.println("Logging out...");

                default -> System.out.println("[X] Invalid choice. Please enter 1-4.\n");
            }

        } while (choice != 4);
    }

    // ═══════════════════════════════════════════════════════════════════ //
    //  Safe integer reader – won't crash on bad input
    // ═══════════════════════════════════════════════════════════════════ //
    private static int readInt(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}