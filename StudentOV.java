import java.util.Scanner;

public class StudentOV {
    String EnrollmentNO;
    String Name;
    float M1, M2, M3, Total;

    StudentOV(){
        EnrollmentNO="";
        Name="";
        M1=M2=M3=0;
    }

    StudentOV(String EnrollmentNO, String Name, float M1, float M2, float M3){
        this.EnrollmentNO=EnrollmentNO;
        this.Name=Name;
        this.M1=M1;
        this.M2=M2;
        this.M3=M3;

        CalculateTotal();
    }

    void GetDetails(Scanner ip){
        System.out.println("Enter the enrollment NO: ");
        EnrollmentNO=ip.nextLine();
        
        System.out.println("Enter the name: ");
        Name=ip.nextLine();
        
        System.out.println("Enter the marks in 3 subjects: ");
        M1=ip.nextFloat();
        M2=ip.nextFloat();
        M3=ip.nextFloat();
        ip.nextLine();

        CalculateTotal();
    }

    void Display(){
        System.out.println("Enrollment number: "+EnrollmentNO);
        System.out.println("Name: "+Name);
        System.out.println("M1: "+M1);
        System.out.println("M2: "+M2);
        System.out.println("M3: "+M3);
        System.out.println("Total: "+Total);
    }

    void CalculateTotal(){
        if(M1>=50 && M2>=50 && M3>=50){
            Total=M1+M2+M3;
        }else{
            Total=0;
        }
    }

    public static void main(String[] args) {
        Scanner ip=new Scanner(System.in);
        StudentOV S[] = new StudentOV[3];
        
        for(int i = 0; i < 3; i++) {
            System.out.println("\nEnter details of Student " + (i+1));
            S[i] = new StudentOV();
            S[i].GetDetails(ip);
        }

        // Display
        for(int i = 0; i < 3; i++) {
            System.out.println("\nStudent " + (i+1) + " Details:");
            S[i].Display();
        }

        ip.close();
    }
}
