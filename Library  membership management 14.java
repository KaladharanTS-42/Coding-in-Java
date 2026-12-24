
import java.util.Scanner;

class Member {

    int memberId;
    String name;
    String membershipType;

    static String libraryName = "Central Library";
    static int totalMembers = 0;

    Member(int memberId, String name, String membershipType) {
        this.memberId = memberId;
        this.name = name;
        this.membershipType = membershipType;

        totalMembers++;
    }

    void displayDetails() {
        System.out.println("\n----- MEMBER DETAILS -----");
        System.out.println("Library Name    : " + libraryName);
        System.out.println("Member ID       : " + this.memberId);
        System.out.println("Member Name     : " + this.name);
        System.out.println("Membership Type : " + this.membershipType);
    }

    static void displayTotalMembers() {
        System.out.println("\nTotal Members: " + totalMembers);
    }
}

public class LibraryMembershipManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== LIBRARY MEMBERSHIP SYSTEM =====");

        System.out.print("Enter Member ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Member Name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter Membership Type: ");
        String type1 = sc.nextLine();

        Member m1 = new Member(id1, name1, type1);

        System.out.print("\nEnter Member ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Member Name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter Membership Type: ");
        String type2 = sc.nextLine();

        Member m2 = new Member(id2, name2, type2);

        m1.displayDetails();
        m2.displayDetails();

        Member.displayTotalMembers();

        sc.close();
    }
}
