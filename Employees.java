import java.util.Scanner;

public class Employees {
    int EID;
    int Salary;
    String Name;
    String Dept;

    void getDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee ID: ");
        EID = sc.nextInt();
        System.out.println("Enter Employee Name: ");
        Name = sc.nextLine();
        System.out.println("Enter Employee Department: ");
        Dept = sc.nextLine();
        System.out.println("Enter Employee Salary: ");
        Salary = sc.nextInt();

        sc.close();
    }

    void displayDetails() {
        System.out.println("Employee ID: " + EID);
        System.out.println("Employee Name: " + Name);
        System.out.println("Employee Department: " + Dept);
        System.out.println("Employee Salary: " + Salary);
    }

    public static void main(String[] args) {
        Employees emp = new Employees();
        emp.getDetails();
        System.out.printf("The output ", emp.displayDetails());
    }
}
