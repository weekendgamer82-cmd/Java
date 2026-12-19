import java.util.Scanner;

public class Person {
    String Name, Address, Email;
    int Number;

    Person(){
        Name="";
        Address="";
        Email="";
        Number=0;
    }

    Person(String Name, String Address, String Email, int Number){
        this.Name=Name;
        this.Address=Address;
        this.Email=Email;
        this.Number=Number;
    }

    void GetDetails(Scanner ip){
        System.out.println("Name: ");
        Name=ip.nextLine();
        System.out.println("Address: ");
        Address=ip.nextLine();
        System.out.println("Email: ");
        Email=ip.nextLine();
        System.out.println("Number: ");
        Number=ip.nextInt();
    }

    void Display(){
        System.out.println("Name: "+ Name);
        System.out.println("Address: "+ Address);
        System.out.println("Email: "+ Email);
        System.out.println("Number: "+ Number);
    }

    public static void main(String[] args) {
        Scanner ip=new Scanner(System.in);
        Person P1=new Person(null, null, null, 0);
        Person P2=new Person("A", "Indiranagar", "A@gamil.com", 100);
        System.out.println("Enter the details: ");
        P1.GetDetails(ip);
        P1.Display();
        P2.Display();
    }
}
