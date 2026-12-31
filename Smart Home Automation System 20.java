
import java.util.Scanner;

interface SmartDevice {
    void turnOn();
    void turnOff();
    void displayStatus();
}

class Light implements SmartDevice {
    boolean status = false;

    public void turnOn() {
        status = true;
        System.out.println("Light is turned ON.");
    }

    public void turnOff() {
        status = false;
        System.out.println("Light is turned OFF.");
    }

    public void displayStatus() {
        System.out.println("Light Status: "
                + (status ? "ON" : "OFF"));
    }
}

class Fan implements SmartDevice {
    boolean status = false;

    public void turnOn() {
        status = true;
        System.out.println("Fan is turned ON.");
    }

    public void turnOff() {
        status = false;
        System.out.println("Fan is turned OFF.");
    }

    public void displayStatus() {
        System.out.println("Fan Status: "
                + (status ? "ON" : "OFF"));
    }
}

class AC implements SmartDevice {
    boolean status = false;

    public void turnOn() {
        status = true;
        System.out.println("AC is turned ON.");
    }

    public void turnOff() {
        status = false;
        System.out.println("AC is turned OFF.");
    }

    public void displayStatus() {
        System.out.println("AC Status: "
                + (status ? "ON" : "OFF"));
    }
}

public class SmartHomeAutomationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SmartDevice[] devices = {
            new Light(),
            new Fan(),
            new AC()
        };

        int device, choice;

        do {
            System.out.println("\n===== SMART HOME AUTOMATION =====");
            System.out.println("1. Light");
            System.out.println("2. Fan");
            System.out.println("3. AC");
            System.out.println("4. Exit");

            System.out.print("Select Device: ");
            device = sc.nextInt();

            if (device >= 1 && device <= 3) {
                SmartDevice selectedDevice = devices[device - 1];

                System.out.println("\n1. Turn ON");
                System.out.println("2. Turn OFF");
                System.out.println("3. Check Status");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        selectedDevice.turnOn();
                        break;

                    case 2:
                        selectedDevice.turnOff();
                        break;

                    case 3:
                        selectedDevice.displayStatus();
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }
            } else if (device != 4) {
                System.out.println("Invalid Device!");
            }

        } while (device != 4);

        System.out.println("Smart Home System Closed!");
        sc.close();
    }
}
