public abstract class Person {
    private String id;
    private String firstName;
    private String lastName;
    private String phone;

    public Person(String id, String firstName, String lastName, String phone) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }

    // Getters (Encapsulation)
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getPhone() {
        return phone;
    }

    // Abstract method (Abstraction + Polymorphism)
    public abstract void displayInfo();
}