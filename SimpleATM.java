import java.util.InputMismatchException;
import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0.0;
        }
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount. Must be positive.");
            return false;
        }
        this.balance += amount;
        System.out.printf("✅ Deposit successful. New balance: $%.2f%n", this.balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount. Must be positive.");
            return false;
        }
        if (amount > this.balance) {
            System.out.println("❌ Insufficient funds.");
            return false;
        }
        this.balance -= amount;
        System.out.printf("✅ Withdrawal successful. New balance: $%.2f%n", this.balance);
        return true;
    }
}

public class SimpleATM {
    public static void main(String[] args) {
        // Try-with-resources automatically closes the Scanner upon exit
        try (Scanner scanner = new Scanner(System.in)) {
            BankAccount account = new BankAccount(500.00);
            boolean running = true;

            System.out.println("=== WELCOME TO SIMPLE ATM ===");

            while (running) {
                System.out.println("\n-----------------------------");
                System.out.printf("Current Balance: $%.2f%n", account.getBalance());
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Exit");
                System.out.print("Choose an option (1-3): ");

                try {
                    int choice = scanner.nextInt();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter amount to deposit: ");
                            double depositAmount = scanner.nextDouble();
                            account.deposit(depositAmount);
                            break;

                        case 2:
                            System.out.print("Enter amount to withdraw: ");
                            double withdrawAmount = scanner.nextDouble();
                            account.withdraw(withdrawAmount);
                            break;

                        case 3:
                            System.out.println("Thank you for using Simple ATM. Goodbye!");
                            running = false;
                            break;

                        default:
                            System.out.println("❌ Invalid choice. Please select 1, 2, or 3.");
                            break;
                    }
                } catch (InputMismatchException e) {
                    System.out.println("❌ Invalid input! Please enter a numerical value.");
                    scanner.nextLine(); // Clear the invalid input from buffer
                }
            }
        }
    }
}