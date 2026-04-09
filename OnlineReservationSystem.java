import java.util.Scanner;

public class OnlineReservationSystem {

    static Scanner scanner = new Scanner(System.in);

    // Default login credentials
    static String username = "admin";
    static String password = "1234";

    public static void main(String[] args) {

        if (login()) {
            int choice;

            do {
                System.out.println("\n===== ONLINE RESERVATION SYSTEM =====");
                System.out.println("1. Reservation");
                System.out.println("2. Cancellation");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        reservation();
                        break;
                    case 2:
                        cancellation();
                        break;
                    case 3:
                        System.out.println("Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 3);
        }
    }

    // LOGIN MODULE
    static boolean login() {
        System.out.println("===== LOGIN =====");

        System.out.print("Enter Username: ");
        String user = scanner.next();

        System.out.print("Enter Password: ");
        String pass = scanner.next();

        if (user.equals(username) && pass.equals(password)) {
            System.out.println("Login Successful!");
            return true;
        } else {
            System.out.println("Invalid Credentials!");
            return false;
        }
    }

    // RESERVATION MODULE
    static void reservation() {
        System.out.println("\n===== RESERVATION FORM =====");

        System.out.print("Enter Name: ");
        String name = scanner.next();

        System.out.print("Train Number: ");
        int trainNo = scanner.nextInt();

        System.out.print("Class Type (Sleeper/AC): ");
        String classType = scanner.next();

        System.out.print("Date of Journey: ");
        String date = scanner.next();

        System.out.print("From: ");
        String from = scanner.next();

        System.out.print("To: ");
        String to = scanner.next();

        System.out.println("\nReservation Successful!");
        System.out.println("PNR Number: " + (int) (Math.random() * 10000));
    }

    // CANCELLATION MODULE
    static void cancellation() {
        System.out.println("\n===== CANCELLATION =====");

        System.out.print("Enter PNR Number: ");
        int pnr = scanner.nextInt();

        System.out.println("Fetching details for PNR: " + pnr);

        System.out.print("Confirm cancellation? (yes/no): ");
        String confirm = scanner.next();

        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println("Ticket Cancelled Successfully!");
        } else {
            System.out.println("Cancellation Aborted!");
        }
    }
}