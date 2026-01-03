import java.util.Scanner;
import java.util.Random;

class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);
    static String username = "admin";
    static String password = "1234";

    static int pnr;
    static boolean booked = false;

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("   ONLINE RESERVATION SYSTEM");
        System.out.println("=================================");

        login();

        int choice;
        do {
            System.out.println("\n----- MAIN MENU -----");
            System.out.println("1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    reservation();
                    break;
                case 2:
                    cancellation();
                    break;
                case 3:
                    System.out.println("Thank you for using Online Reservation System!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 3);
    }

    // LOGIN MODULE
    static void login() {
        String user, pass;

        while (true) {
            System.out.print("Enter Username: ");
            user = sc.next();
            System.out.print("Enter Password: ");
            pass = sc.next();

            if (user.equals(username) && pass.equals(password)) {
                System.out.println("Login Successful!");
                break;
            } else {
                System.out.println("Invalid Login! Try again.\n");
            }
        }
    }

    // RESERVATION MODULE
    static void reservation() {
        sc.nextLine(); // clear buffer

        System.out.println("\n----- RESERVATION FORM -----");
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("Enter Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Enter Journey Date: ");
        String date = sc.nextLine();

        System.out.print("From (Place): ");
        String from = sc.nextLine();

        System.out.print("To (Destination): ");
        String to = sc.nextLine();

        Random rand = new Random();
        pnr = rand.nextInt(900000) + 100000;
        booked = true;

        System.out.println("\nReservation Successful!");
        System.out.println("Your PNR Number is: " + pnr);
    }

    // CANCELLATION MODULE
    static void cancellation() {
        if (!booked) {
            System.out.println("No reservation found!");
            return;
        }

        System.out.print("Enter PNR Number to Cancel: ");
        int enteredPNR = sc.nextInt();

        if (enteredPNR == pnr) {
            System.out.print("Confirm Cancellation (yes/no): ");
            String confirm = sc.next();

            if (confirm.equalsIgnoreCase("yes")) {
                booked = false;
                System.out.println("Reservation Cancelled Successfully!");
            } else {
                System.out.println("Cancellation Aborted.");
            }
        } else {
            System.out.println("Invalid PNR Number!");
        }
    }
}
