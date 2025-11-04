public class Teacher extends Person {
    private String ID;
    private String title;

    public Teacher(String fullName, String email, String ID, String title) {
        super(fullName, email);
        this.ID = ID;
        this.title = title;
    }

    @Override
    public String toString() {
        return "Teacher[name="
                + super.fullName
                + ",email="
                + super.email
                + ",ID="
                + this.ID
                + ",title="
                + this.title
                + "]";
    }
}