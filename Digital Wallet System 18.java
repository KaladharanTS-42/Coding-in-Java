
import java.util.Scanner;

class DigitalWallet {
    private String userName;
    private double balance;

    DigitalWallet(String userName, double balance) {
        this.userName = userName;
        this.balance = balance;
    }

    public String getUserName() {
        return userName;
    }

    public double getBalance() {
        return balance;
    }

    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Money Added Successfully!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    public void withdrawMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient Wallet Balance!");
        } else {
            balance -= amount;
            System.out.println("Money Withdrawn Successfully!");
        }
    }

    public void displayDetails() {
        System.out.println("\n--- Wallet Details ---");
        System.out.println("User Name: " + userName);
        System.out.println("Wallet Balance: Rs." + balance);
    }
}

public class DigitalWalletSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User Name: ");
        String name = sc.nextLine();

        DigitalWallet wallet = new DigitalWallet(name, 1000);

        int choice;
        double amount;

        do {
            System.out.println("\n===== DIGITAL WALLET =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Add Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Display Details");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Wallet Balance: Rs." 
                            + wallet.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to add: Rs.");
                    amount = sc.nextDouble();
                    wallet.addMoney(amount);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: Rs.");
                    amount = sc.nextDouble();
                    wallet.withdrawMoney(amount);
                    break;

                case 4:
                    wallet.displayDetails();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
