
import java.util.Scanner;

class BankAccount {
    double balance = 10000;

    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be greater than zero!"
            );
        }

        balance += amount;
        System.out.println("Amount Deposited Successfully!");
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Amount must be greater than zero!"
            );
        }

        if (amount > balance) {
            throw new ArithmeticException(
                "Insufficient Balance!"
            );
        }

        balance -= amount;
        System.out.println("Amount Withdrawn Successfully!");
    }

    void checkBalance() {
        System.out.println("Current Balance: Rs." + balance);
    }
}

public class BankingErrorManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount();

        int choice;
        double amount;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: Rs.");
                        amount = sc.nextDouble();
                        account.deposit(amount);
                        break;

                    case 2:
                        System.out.print("Enter withdrawal amount: Rs.");
                        amount = sc.nextDouble();
                        account.withdraw(amount);
                        break;

                    case 3:
                        account.checkBalance();
                        break;

                    case 4:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Invalid Input!");
                sc.nextLine();
            }

        } while (choice != 4);

        sc.close();
    }
}
