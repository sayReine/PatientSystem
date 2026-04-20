public class Main {
    public static void main(String[] args) {

        Patient p = new Patient("1", "Alice", "Smith", "0780000000", "P101", "Flu");
        Doctor d = new Doctor("2", "Dr. John", "Doe", "0790000000", "General");

        Appointment appt = new Appointment(p, d, "2026-04-20");
        MedicalRecord record = new MedicalRecord(p, "Flu", "Medication");

        // Polymorphism
        p.displayInfo();
        System.out.println();
        d.displayInfo();
        System.out.println();

        appt.showAppointment();
        System.out.println();

        record.displayRecord();
    }
}