package hospital;

public abstract class Person {
    private final String firstName;
    private final String lastName;
    private final String phone;

    public Person(String firstName, String lastName, String phone, String s) throws Throwable {
        if (firstName == null || firstName.trim().isEmpty())
            throw new Throwable("First name cannot be blank.");
        if (lastName == null || lastName.trim().isEmpty())
            throw new Throwable("Last name cannot be blank.");
        if (phone == null || !phone.matches("\\+?[0-9]{7,15}"))
            throw new Throwable("Phone '" + phone + "' is invalid.");

        this.firstName = firstName;
        this.lastName  = lastName;
        this.phone     = phone;
    }

    public String getFullName() { return firstName + " " + lastName; }
    public String getPhone()    { return phone; }

    public abstract void displayInfo();
}