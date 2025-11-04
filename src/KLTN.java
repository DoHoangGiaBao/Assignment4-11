public class KLTN<T extends Student, V extends Person> implements Comparable<KLTN<Student, Person>>  {
    private T student;
    private V advisor;
    private String topic;

    public KLTN(T student, V advisor, String topic) {
        this.student = student;
        this.advisor = advisor;
        this.topic = topic;
    }

    public T getStudent() {
        return student;
    }

    public void setStudent(T student) {
        this.student = student;
    }

    public V getAdvisor() {
        return advisor;
    }

    public void setAdvisor(V advisor) {
        this.advisor = advisor;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    @Override
    public String toString() {
        return "Topic[name="
                + this.topic
                + ",student="
                + this.student
                + ",advisor"
                + this.advisor
                + "]";
    }

    @Override
    public int compareTo(KLTN<Student, Person> studentPersonKLTN) {
        return this.topic.compareToIgnoreCase(studentPersonKLTN.topic);
    }
}