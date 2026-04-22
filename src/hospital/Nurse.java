package hospital;

public class Nurse extends Person{
    private String specialisation;

    public Nurse(String id, String firstName, String lastName, String phone,String specialisation) throws Throwable {
        super(id, firstName, lastName, phone);
        this.specialisation = specialisation;
    }

    @Override
    public void displayInfo() {

        System.out.println("Doctor: " + getFullName());
        System.out.println("Specialization: " + specialisation);
    }
}
