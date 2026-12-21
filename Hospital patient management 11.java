
import java.util.Scanner;

class Patient {

    int patientId;
    String name;
    int age;
    String disease;

    void getDetails(Scanner sc) {

        System.out.print("Enter Patient ID: ");
        patientId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        name = sc.nextLine();

        System.out.print("Enter Patient Age: ");
        age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        disease = sc.nextLine();
    }

    void displayDetails() {

        System.out.println("\n----- PATIENT DETAILS -----");
        System.out.println("Patient ID : " + patientId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Disease    : " + disease);
    }
}

public class HospitalPatientManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Patient p = new Patient();

        System.out.println("===== HOSPITAL PATIENT MANAGEMENT =====");

        p.getDetails(sc);
        p.displayDetails();

        sc.close();
    }
}
