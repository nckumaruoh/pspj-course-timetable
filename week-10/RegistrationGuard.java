import java.util.InputMismatchException;
import java.util.Scanner;
/** Week 10 — validate the maximum number of registrations. */
public class RegistrationGuard {
    static void validateCount(int count) {
        if (count < 1 || count > 6) throw new IllegalArgumentException("Select between 1 and 6 courses.");
    }
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Number of selected courses: ");
            validateCount(input.nextInt());
            System.out.println("Registration count accepted.");
        } catch (InputMismatchException e) {
            System.out.println("Enter a whole number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Registration rejected: " + e.getMessage());
        }
    }
}
