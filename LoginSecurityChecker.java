
import java.util.Scanner;

public class LoginSecurityChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String correctUsername = "admin";
        String correctPassword = "Java@123";

        int attempts = 0;
        boolean loginSuccess = false;

        System.out.println("================================");
        System.out.println("      LOGIN SECURITY SYSTEM");
        System.out.println("================================");

        while (attempts < 3) {

            System.out.print("\nEnter username: ");
            String username = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (username.equals(correctUsername) &&
                password.equals(correctPassword)) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome, Admin.");

                loginSuccess = true;
                break;

            } else {

                attempts++;

                System.out.println("Invalid username or password!");
                System.out.println("Attempts remaining: " +
                                   (3 - attempts));
            }
        }

        if (!loginSuccess) {
            System.out.println("\nSECURITY ALERT!");
            System.out.println("Account temporarily locked.");
            System.out.println("Maximum login attempts exceeded.");
        }

        sc.close();
    }
}