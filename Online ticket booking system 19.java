
import java.util.Scanner;

abstract class TicketBooking {
    String passengerName;
    int tickets;
    double ticketPrice;

    TicketBooking(String passengerName, int tickets,
                  double ticketPrice) {
        this.passengerName = passengerName;
        this.tickets = tickets;
        this.ticketPrice = ticketPrice;
    }

    abstract void calculateFare();

    void displayDetails() {
        System.out.println("\n--- Booking Details ---");
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Number of Tickets: " + tickets);
    }
}

class BusTicket extends TicketBooking {
    BusTicket(String name, int tickets) {
        super(name, tickets, 250);
    }

    @Override
    void calculateFare() {
        double total = tickets * ticketPrice;

        displayDetails();
        System.out.println("Ticket Type: Bus");
        System.out.println("Total Fare: Rs." + total);
    }
}

class TrainTicket extends TicketBooking {
    TrainTicket(String name, int tickets) {
        super(name, tickets, 400);
    }

    @Override
    void calculateFare() {
        double total = tickets * ticketPrice;

        displayDetails();
        System.out.println("Ticket Type: Train");
        System.out.println("Total Fare: Rs." + total);
    }
}

class MovieTicket extends TicketBooking {
    MovieTicket(String name, int tickets) {
        super(name, tickets, 180);
    }

    @Override
    void calculateFare() {
        double total = tickets * ticketPrice;

        displayDetails();
        System.out.println("Ticket Type: Movie");
        System.out.println("Total Fare: Rs." + total);
    }
}

public class OnlineTicketBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TicketBooking booking = null;

        System.out.println("===== ONLINE TICKET BOOKING =====");
        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Number of Tickets: ");
        int tickets = sc.nextInt();

        if (tickets <= 0) {
            System.out.println("Invalid Number of Tickets!");
            sc.close();
            return;
        }

        System.out.println("\n--- Ticket Options ---");
        System.out.println("1. Bus Ticket");
        System.out.println("2. Train Ticket");
        System.out.println("3. Movie Ticket");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                booking = new BusTicket(name, tickets);
                break;

            case 2:
                booking = new TrainTicket(name, tickets);
                break;

            case 3:
                booking = new MovieTicket(name, tickets);
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        if (booking != null) {
            booking.calculateFare();
            System.out.println("Booking Successful!");
        }

        sc.close();
    }
}
