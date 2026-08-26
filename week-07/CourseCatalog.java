/** Week 7 — methods make the timetable reusable. */
public class CourseCatalog {
    static void printCourse(String code, String name, String slot) {
        System.out.printf("%-10s %-30s %s%n", code, name, slot);
    }
    static boolean hasClash(String first, String second) { return first.equals(second); }
    public static void main(String[] args) {
        String pspj = "Mon 09:00";
        printCourse("26SC1101E", "PSPJ", pspj);
        printCourse("26SC2102", "DBMS", "Tue 11:00");
        System.out.println("Clash check: " + hasClash(pspj, "Tue 11:00"));
    }
}
