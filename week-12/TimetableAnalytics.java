import java.util.ArrayList;
import java.util.List;

/** Week 12 release: registers courses, prevents timetable clashes and reports the plan. */
public class TimetableAnalytics {
    record Registration(String code, String title, String day, int hour) { }
    private final List<Registration> registrations = new ArrayList<>();

    private boolean register(String code, String title, String day, int hour) {
        for (Registration r : registrations)
            if (r.day().equalsIgnoreCase(day) && r.hour() == hour) return false;
        registrations.add(new Registration(code, title, day, hour));
        return true;
    }
    private void printTimetable() {
        long monday = registrations.stream().filter(r -> r.day().equals("Mon")).count();
        double averageHour = registrations.stream().mapToInt(Registration::hour).average().orElse(0);
        System.out.println("COURSE REGISTRATION & TIMETABLE — FINAL RELEASE");
        for (Registration r : registrations)
            System.out.printf("%s | %-18s | %s %02d:00%n", r.code(), r.title(), r.day(), r.hour());
        System.out.printf("Registered courses: %d | Monday courses: %d | Average start: %.1f%n",
                registrations.size(), monday, averageHour);
    }
    public static void main(String[] args) {
        TimetableAnalytics timetable = new TimetableAnalytics();
        System.out.println("PSPJ registration: " + timetable.register("26SC1101E", "PSPJ", "Mon", 9));
        System.out.println("DS registration: " + timetable.register("26SC2102", "Data Structures", "Tue", 11));
        System.out.println("OS registration: " + timetable.register("26SC2103", "Operating Systems", "Thu", 14));
        System.out.println("Clashing registration: " + timetable.register("26SC9999", "Clash Test", "Mon", 9));
        timetable.printTimetable();
    }
}
