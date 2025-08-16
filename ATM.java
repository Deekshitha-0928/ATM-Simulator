import java.util.Scanner;

public class ATM {
    private static double balance = 1000.0; // Initial balance
    private static final int PIN = 1234;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to Java ATM ===");
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin != PIN) {
            System.out.println("❌ Invalid PIN! Access denied.");
            return;
        }

        int choice;
        do {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> checkBalance();
                case 2 -> deposit(sc);
                case 3 -> withdraw(sc);
                case 4 -> System.out.println("✅ Thank you for using the ATM!");
                default -> System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }

    static void checkBalance() {
        System.out.println("💳 Current Balance: ₹" + balance);
    }

    static void deposit(Scanner sc) {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposited: ₹" + amount);
            checkBalance();
        } else {
            System.out.println("❌ Invalid amount.");
        }
    }

    static void withdraw(Scanner sc) {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Withdrawn: ₹" + amount);
            checkBalance();
        } else {
            System.out.println("❌ Insufficient balance or invalid amount.");
        }
    }
}
