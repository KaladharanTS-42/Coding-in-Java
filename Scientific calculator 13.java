
import java.util.Scanner;

class Calculator {

    double calculate(double a, double b) {
        return a + b;
    }

    double calculate(double a, double b, int choice) {

        switch (choice) {
            case 1:
                return a - b;

            case 2:
                return a * b;

            case 3:
                if (b != 0) {
                    return a / b;
                } else {
                    System.out.println("Division by zero is not allowed!");
                    return 0;
                }

            default:
                System.out.println("Invalid Choice!");
                return 0;
        }
    }

    double calculate(double a) {
        return Math.sqrt(a);
    }

    double calculate(int a, int b) {
        return Math.pow(a, b);
    }
}

public class ScientificCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator c = new Calculator();

        int choice;
        double a, b;

        System.out.println("===== SCIENTIFIC CALCULATOR =====");

        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Square Root");
        System.out.println("6. Power");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        if (choice >= 1 && choice <= 4) {

            System.out.print("Enter first number: ");
            a = sc.nextDouble();

            System.out.print("Enter second number: ");
            b = sc.nextDouble();

            double result;

            if (choice == 1) {
                result = c.calculate(a, b);
            } else {
                result = c.calculate(a, b, choice);
            }

            System.out.println("Result: " + result);

        } else if (choice == 5) {

            System.out.print("Enter number: ");
            a = sc.nextDouble();

            if (a >= 0) {
                System.out.println("Square Root: " + c.calculate(a));
            } else {
                System.out.println("Invalid Number!");
            }

        } else if (choice == 6) {

            System.out.print("Enter base: ");
            int base = sc.nextInt();

            System.out.print("Enter power: ");
            int power = sc.nextInt();

            System.out.println("Result: " + c.calculate(base, power));

        } else {
            System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}
