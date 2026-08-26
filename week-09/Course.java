/** Week 9 — Course is an object with behaviour. */
public class Course {
    private final String code;
    private final String title;
    private final String slot;
    Course(String code, String title, String slot) { this.code = code; this.title = title; this.slot = slot; }
    boolean clashesWith(Course other) { return slot.equals(other.slot); }
    public String toString() { return code + " | " + title + " | " + slot; }
}
class CourseDemo {
    public static void main(String[] args) {
        Course pspj = new Course("26SC1101E", "PSPJ", "Mon 09:00");
        Course dbms = new Course("26SC2102", "DBMS", "Tue 11:00");
        System.out.println(pspj);
        System.out.println("Clash with DBMS: " + pspj.clashesWith(dbms));
    }
}
