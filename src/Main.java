public class Main {
    /**
     * Main method to run the program
     */
    public static void main(String[] args) {
        Student s1 = new Student("Student1", "s1@student.edu", "001");
        Student s2 = new Student("Student2", "s2@student.edu", "002");
        Student s3 = new Student("Student3", "s3@student.edu", "003");

        Teacher t1 = new Teacher("Teacher 1", "t1@teacher.edu", "100", "Dr");
        Advisor a1 = new Advisor("Advisor1", "a1@advisor.edu");

        ListSortable<KLTN<Student, Person>> list = new ListSortable<>();

        list.add(new KLTN<>(s1, t1, "B topic"));
        list.add(new KLTN<>(s2, t1, "D topic"));
        list.add(new KLTN<>(s3, a1, "A topic"));

        System.out.println("List before sorted");
        list.print();

        list.sort();
        System.out.println("\nList after sorted");
        list.print();
    }
}