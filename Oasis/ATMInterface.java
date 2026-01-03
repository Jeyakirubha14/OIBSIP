import java.util.ArrayList;
import java.util.Scanner;

class ATM {
    private double balance = 10000; // initial balance
    private ArrayList<String> transactionHistory = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    // Check Balance
    void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    // Deposit Money
    void deposit() {
        System.out.print("Enter amount to deposit: ₹");
        double amount = sc.nextDouble();

        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited: ₹" + amount);
            System.out.println("Amount deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw Money
    void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = sc.nextDouble();

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: ₹" + amount);
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Transfer Money
    void transfer() {
        System.out.print("Enter transfer amount: ₹");
        double amount = sc.nextDouble();

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Transferred: ₹" + amount);
            System.out.println("Amount transferred successfully.");
        } else {
            System.out.println("Transfer failed due to insufficient balance.");
        }
    }

    // Transaction History
    void transactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("Transaction History:");
            for (String t : transactionHistory) {
                System.out.println(t);
            }
        }
    }
}

public class ATMInterface {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        int userId = 1234;
        int pin = 4321;

        System.out.print("Enter User ID: ");
        int uid = sc.nextInt();

        System.out.print("Enter PIN: ");
        int upin = sc.nextInt();

        if (uid == userId && upin == pin) {
            System.out.println("\nLogin Successful!");

            int choice;
            do {
                System.out.println("\n--- ATM MENU ---");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Transaction History");
                System.out.println("6. Quit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        atm.checkBalance();
                        break;
                    case 2:
                        atm.deposit();
                        break;
                    case 3:
                        atm.withdraw();
                        break;
                    case 4:
                        atm.transfer();
                        break;
                    case 5:
                        atm.transactionHistory();
                        break;
                    case 6:
                        System.out.println("Thank you for using ATM. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } while (choice != 6);

        } else {
            System.out.println("Invalid User ID or PIN.");
        }

        sc.close();
    }
}
