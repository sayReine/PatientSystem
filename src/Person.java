import exceptions.InvalidPatientDataException;

/**
 * Abstract base class representing any person in the hospital system.
 * ID is auto-generated per subclass — no need for the user to supply it twice.
 */
public abstract class Person {
    private final String firstName;
    private final String lastName;
    private final String phone;

    public Person(String firstName, String lastName, String phone) throws InvalidPatientDataException {
        validateName(firstName, "First name");
        validateName(lastName, "Last name");
        validatePhone(phone);
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }

    // --- Validation helpers (unchecked exceptions) ---

    private void validateName(String name, String field) throws InvalidPatientDataException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidPatientDataException(field + " cannot be blank.");
        }
        if (!name.matches("[A-Za-z .'-]+")) {
            throw new InvalidPatientDataException(field + " '" + name + "' contains invalid characters.");
        }
    }

    private void validatePhone(String phone) throws InvalidPatientDataException {
        if (phone == null || phone.trim().isEmpty()) {
            throw new InvalidPatientDataException("Phone number cannot be blank.");
        }
        if (!phone.matches("\\+?[0-9]{7,15}")) {
            throw new InvalidPatientDataException(
                    "Phone '" + phone + "' is invalid. Use 7–15 digits, optional leading '+'.");
        }
    }

    // --- Getters ---

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getPhone() {
        return phone;
    }

    // --- Polymorphic display ---
    public abstract void displayInfo();
}