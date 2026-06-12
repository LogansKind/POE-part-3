import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Login login = new Login();
        Scanner scanner = new Scanner(System.in);

        // === PART 1: REGISTRATION ===
        System.out.println("=== Registration ===");
        System.out.print("First name: ");
        String fn = scanner.nextLine();
        System.out.print("Last name: ");
        String ln = scanner.nextLine();
        System.out.print("Username: ");
        String un = scanner.nextLine();
        System.out.print("Password: ");
        String pw = scanner.nextLine();
        System.out.println(login.registerUser(fn, ln, un, pw));

        // === PART 1: LOGIN ===
        System.out.println("\nPlease log in now");
        System.out.print("Enter your Username: ");
        String loginUser = scanner.nextLine();
        System.out.print("Enter your Password: ");
        String loginPass = scanner.nextLine();
        System.out.println(login.loginUser(loginUser, loginPass));

        // === PART 2: ONLY RUN IF LOGGED IN ===
        if(login.isLoggedIn()){
            QuickChat chat = new QuickChat();
            chat.displayMenu();        } else {
            System.out.println("Login failed. Cannot access QuickChat.");
        }
        scanner.close();
    }
}