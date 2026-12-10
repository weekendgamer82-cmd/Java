import java.util.Scanner;

public class Employee {
    String Name, ID;
    float Base, Bonus, Total, Tax;
    int Hours;

    void GetDetails(){
        Scanner ip=new Scanner(System.in);
        
        System.out.println("Enter the ID: ");
        ID=ip.nextLine();
        System.out.println("Enter the name: ");
        Name=ip.nextLine();

        System.out.println("Enter the no of hours worked: ");
        Hours=ip.nextInt();
        System.out.println("Enter the base salary: ");
        Base=ip.nextFloat();

        ip.close();
    }

    void CalcSalary(){
        Tax=Base*10f/100;
        Bonus=0;

        if (Hours >= 50){
            Bonus=Base*15f/100;
        }else if(Hours >= 60){
            Bonus=Base*20f/100;
        }else{
            Bonus=Base*30f/100;
        }

        Total=Base+Bonus-Tax;
    }

    void Display(){
        System.out.println("Employee salary caculation: ");
        System.out.println("ID: " + ID);
        System.out.println("Name: "+ Name);
        System.out.println("Hours worked: "+ Hours);
        System.out.println("Base salary: "+ Base);
        System.out.println("Bonus (Minimum 50 hours): "+ Bonus);
        System.out.println("Total salary after tax and bonus: "+Total);
    }

    public static void main(String[] args){
        Employee Emp=new Employee();
        Emp.GetDetails();
        Emp.CalcSalary();
        Emp.Display();
    }
}
