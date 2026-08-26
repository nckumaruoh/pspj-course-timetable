import java.util.List;
/** Week 12 — collection and stream analytics over final registrations. */
public class TimetableAnalytics {
    record Registration(String code, String day, int hour) { }
    public static void main(String[] args) {
        List<Registration> registrations = List.of(
            new Registration("26SC1101E", "Mon", 9), new Registration("26SC2102", "Tue", 11),
            new Registration("26SC2103", "Thu", 14), new Registration("26SC2104", "Mon", 15));
        long mondayCourses = registrations.stream().filter(r -> r.day().equals("Mon")).count();
        double averageHour = registrations.stream().mapToInt(Registration::hour).average().orElse(0);
        System.out.println("Registered courses: " + registrations.size());
        System.out.println("Monday courses: " + mondayCourses);
        System.out.printf("Average start hour: %.1f%n", averageHour);
    }
}
