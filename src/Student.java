public class Student extends Person {
    private String ID;

    public Student(String fullName, String email, String ID) {
        super(fullName, email);
        this.ID = ID;
    }

    @Override
    public String toString() {
        return "Student[name="
                + super.fullName
                + ",email="
                + super.email
                + ",ID="
                + this.ID
                + "]";
    }
}