
import java.util.Scanner;

class Employee {

    int employeeId;
    String name;
    double basicSalary;
    double hra;
    double da;
    double totalSalary;

    Employee(int id, String n, double salary) {
        employeeId = id;
        name = n;
        basicSalary = salary;
    }

    void calculateSalary() {
        hra = basicSalary * 0.20;
        da = basicSalary * 0.10;
        totalSalary = basicSalary + hra + da;
    }

    void displayDetails() {
        System.out.println("\n----- EMPLOYEE PAYSLIP -----");
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Employee Name : " + name);
        System.out.println("Basic Salary  : Rs." + basicSalary);
        System.out.println("HRA           : Rs." + hra);
        System.out.println("DA            : Rs." + da);
        System.out.println("Total Salary  : Rs." + totalSalary);
    }
}

public class EmployeePayrollSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== EMPLOYEE PAYROLL SYSTEM =====");

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, salary);

        emp.calculateSalary();
        emp.displayDetails();

        sc.close();
    }
}
