
import java.util.Scanner;

class Vehicle {

    String vehicleName;
    double rentPerDay;

    void getDetails(Scanner sc) {

        System.out.print("Enter Vehicle Name: ");
        vehicleName = sc.nextLine();

        System.out.print("Enter Rent Per Day: ");
        rentPerDay = sc.nextDouble();
    }

    void displayDetails() {
        System.out.println("Vehicle Name : " + vehicleName);
        System.out.println("Rent Per Day : Rs." + rentPerDay);
    }
}

class Car extends Vehicle {

    int seats = 5;

    void displayCar() {
        System.out.println("\n----- CAR DETAILS -----");
        displayDetails();
        System.out.println("Seating Capacity: " + seats);
    }
}

class Bike extends Vehicle {

    int engineCC;

    void getBikeDetails(Scanner sc) {
        getDetails(sc);

        System.out.print("Enter Engine CC: ");
        engineCC = sc.nextInt();
    }

    void displayBike() {
        System.out.println("\n----- BIKE DETAILS -----");
        displayDetails();
        System.out.println("Engine Capacity: " + engineCC + " CC");
    }
}

public class VehicleRentalManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Car car = new Car();
        Bike bike = new Bike();

        System.out.println("===== VEHICLE RENTAL MANAGEMENT =====");

        System.out.println("\nEnter Car Details");
        car.getDetails(sc);
        sc.nextLine();

        System.out.println("\nEnter Bike Details");
        bike.getBikeDetails(sc);

        car.displayCar();
        bike.displayBike();

        System.out.print("\nEnter rental days: ");
        int days = sc.nextInt();

        if (days > 0) {
            System.out.println("\n----- RENTAL BILL -----");
            System.out.println("Car Rental Amount : Rs." +
                    (car.rentPerDay * days));

            System.out.println("Bike Rental Amount: Rs." +
                    (bike.rentPerDay * days));
        } else {
            System.out.println("Invalid Rental Days!");
        }

        sc.close();
    }
}
