/**
 * Week 6 — arrays and parallel data.
 * Stores a small registered-course timetable and locates a course by code.
 */
public class CourseTimetable {
    public static void main(String[] args) {
        String[] codes = {"26SC1101E", "26SC2102", "26SC2103"};
        String[] courses = {"PSPJ", "Database Management Systems", "Operating Systems"};
        String[] slots = {"Mon 09:00", "Tue 11:00", "Thu 14:00"};

        System.out.println("Registered courses: " + courses.length);
        for (int i = 0; i < courses.length; i++) {
            System.out.printf("%s | %-31s | %s%n", codes[i], courses[i], slots[i]);
        }

        String target = "26SC1101E";
        for (int i = 0; i < codes.length; i++) {
            if (codes[i].equals(target)) {
                System.out.println("Lookup: " + courses[i] + " is scheduled at " + slots[i]);
                break;
            }
        }
    }
}
