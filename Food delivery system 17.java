
import java.util.Scanner;

class Payment {
    void makePayment(double amount) {
        System.out.println("Processing payment...");
    }
}

class UPI extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Payment Method: UPI");
        System.out.println("Amount Paid: Rs." + amount);
    }
}

class DebitCard extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Payment Method: Debit Card");
        System.out.println("Amount Paid: Rs." + amount);
    }
}

class CashOnDelivery extends Payment {
    @Override
    void makePayment(double amount) {
        System.out.println("Payment Method: Cash on Delivery");
        System.out.println("Amount to Pay: Rs." + amount);
    }
}

public class FoodDeliveryPaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Payment payment;
        double foodAmount, deliveryCharge = 40;

        System.out.println("===== FOOD DELIVERY SYSTEM =====");

        System.out.print("Enter food order amount: Rs.");
        foodAmount = sc.nextDouble();

        if (foodAmount <= 0) {
            System.out.println("Invalid order amount!");
            sc.close();
            return;
        }

        double totalAmount = foodAmount + deliveryCharge;

        System.out.println("\nFood Amount: Rs." + foodAmount);
        System.out.println("Delivery Charge: Rs." + deliveryCharge);
        System.out.println("Total Amount: Rs." + totalAmount);

        System.out.println("\n--- Payment Options ---");
        System.out.println("1. UPI");
        System.out.println("2. Debit Card");
        System.out.println("3. Cash on Delivery");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                payment = new UPI();
                payment.makePayment(totalAmount);
                System.out.println("UPI Payment Successful!");
                break;

            case 2:
                payment = new DebitCard();
                payment.makePayment(totalAmount);
                System.out.println("Card Payment Successful!");
                break;

            case 3:
                payment = new CashOnDelivery();
                payment.makePayment(totalAmount);
                System.out.println("Order Placed Successfully!");
                break;

            default:
                System.out.println("Invalid Payment Choice!");
        }

        sc.close();
    }
}
