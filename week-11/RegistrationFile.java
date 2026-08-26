import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
/** Week 11 — persist registered courses to a text file. */
public class RegistrationFile {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("registered-courses.txt");
        List<String> registered = List.of("26SC1101E,PSPJ,Mon 09:00", "26SC2102,DBMS,Tue 11:00");
        Files.write(file, registered);
        System.out.println("Saved " + Files.readAllLines(file).size() + " registrations to " + file);
    }
}
