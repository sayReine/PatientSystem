package hospital;

public class Main {
    public static void main(String[] args) throws Throwable {

        Hospital hospital = new Hospital();

        // --- Create doctors ---
        Doctor doctor1 = new Doctor("Alice", "Smith", "0781234567", "Cardiology");
        Doctor doctor2 = new Doctor("Bob", "Jones", "0782345678", "Neurology");
        Doctor doctor3 = new Doctor("Carol", "White", "0783456789", "Cardiology"); // same specialization

        // Add to hospital Map — duplicates in specialization handled by Set
        hospital.addDoctor(doctor1);
        hospital.addDoctor(doctor2);
        hospital.addDoctor(doctor3);

        // --- Create patients ---
        Patient patient1 = new Patient("John", "Doe", "0789876543");
        Patient patient2 = new Patient("Jane", "Roe", "0788765432");

        hospital.addPatient(patient1);
        hospital.addPatient(patient2);

        // --- Assign doctors ---
        patient1.assignDoctor(doctor1);
        doctor1.addPatient(patient1);

        patient2.assignDoctor(doctor2);
        doctor2.addPatient(patient2);

        // --- Appointments (List on Doctor) ---
        Appointment appt1 = new Appointment(patient1, doctor1, "2026-05-01");
        Appointment appt2 = new Appointment(patient1, doctor1, "2026-05-15");
        doctor1.addAppointment(appt1);
        doctor1.addAppointment(appt2);

        // --- Medical Records (List on Patient) ---
        MedicalRecord record1 = doctor1.diagnoseAndTreat(patient1, "Hypertension", "Beta blockers");
        MedicalRecord record2 = doctor1.diagnoseAndTreat(patient1, "High cholesterol", "Statins");
        patient1.addMedicalRecord(record1);
        patient1.addMedicalRecord(record2);

        // --- Display info ---
        hospital.displayHospitalSummary();
        System.out.println();
        doctor1.displayInfo();
        System.out.println();
        patient1.displayInfo();
        System.out.println();
        appt1.showAppointment();
        System.out.println();
        record1.displayRecord();

        // --- Retrieve by ID (Map lookup) ---
        System.out.println("\n--- Lookup by ID ---");
        Doctor found = hospital.getDoctorById(doctor1.getDoctorId());
        System.out.println("Found: " + found.getFullName());

        // --- Remove operations ---
        System.out.println("\n--- Remove Operations ---");
        doctor1.removeAppointment(appt2);
        System.out.println("Appointments after removal: " + doctor1.getAppointments().size());

        patient1.removeMedicalRecord(record2);
        System.out.println("Records after removal: " + patient1.getMedicalRecords().size());

        hospital.removePatient(patient2.getPatientId());
        System.out.println("Patients after removal: " + hospital.getAllPatients().size());

        // --- Specializations Set (unique) ---
        System.out.println("\n--- Unique Specializations ---");
        System.out.println(hospital.getSpecializations()); // Cardiology appears only once
    }
}