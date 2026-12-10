import java.util.Scanner;

public class Student {
    String Name;
    int Rollno;
    float M1, M2, M3, M4, M5, Total, Per;

    void GetDetails(){
        Scanner ip=new Scanner(System.in);
        
        System.out.println("Enter the Name: ");
        Name=ip.nextLine();
        System.out.println("Enter the Roll No:");
        Rollno=ip.nextInt();
       
        System.out.println("Enter the marks in 5 subjects: ");
        M1=ip.nextFloat();
        M2=ip.nextFloat();
        M3=ip.nextFloat();
        M4=ip.nextFloat();
        M5=ip.nextFloat();

        ip.close();
    }

    void Display(){
        System.out.println("The name "+ Name);
        System.out.println("The Roll No, "+ Rollno);
        System.out.println("The marks in 5 subjects: ");
        System.out.println("Economics: "+ M1);
        System.out.println("Business Studies: "+ M2);
        System.out.println("Accounts: "+ M3);
        System.out.println("Comp: "+ M4);
        System.out.println("Languages: "+ M5);
        System.out.println("Total: "+ Total);
        System.out.println("Percentage: "+ Per);
    }

    void Calc(){
        Total=M1+M2+M3+M4+M5;
        Per=Total/5;
    }

    public static void main(String[] args){
        Student op=new Student();
        op.GetDetails();
        op.Calc();
        op.Display();
    }
}
