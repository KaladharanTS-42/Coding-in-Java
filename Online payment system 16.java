
import java.util.Scanner;

class Payment {
    void pay(double amount) {
        System.out.println("Processing payment...");
    }
}

class UPIPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Payment Mode: UPI");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("UPI Payment Successful!");
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Payment Mode: Debit/Credit Card");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("Card Payment Successful!");
    }
}

class NetBankingPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Payment Mode: Net Banking");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("Net Banking Payment Successful!");
    }
}

public class OnlinePaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Payment payment;
        double amount;

        System.out.print("Enter payment amount: Rs.");
        amount = sc.nextDouble();

        System.out.println("\n--- Payment Options ---");
        System.out.println("1. UPI Payment");
        System.out.println("2. Card Payment");
        System.out.println("3. Net Banking");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                payment = new UPIPayment();
                payment.pay(amount);
                break;

            case 2:
                payment = new CardPayment();
                payment.pay(amount);
                break;

            case 3:
                payment = new NetBankingPayment();
                payment.pay(amount);
                break;

            default:
                System.out.println("Invalid payment choice!");
        }

        sc.close();
    }
}
