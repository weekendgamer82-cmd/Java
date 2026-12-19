import java.util.Scanner;

public class SumOfDigits {
    int Num, Sum;
   
    void GetNumber(Scanner ip){
        System.out.println("Enter the number: ");
        Num=ip.nextInt();
    }

    void Display(){
        System.out.println("The number is "+ Num);
        System.out.println("The sum of the digits of the number: "+ Sum);
    }

    int SumNum(){
        int Temp=Num;

        while(Temp > 0){
            int Rem=Temp%10;
            Sum=Sum+Rem;
            Temp=Temp/10;
        }

        return Sum;
    }

    public static void main(String[] args) {
        Scanner ip=new Scanner(System.in);
        SumOfDigits ob=new SumOfDigits();

        System.out.println("Program to find the sum of the digits: ");
        ob.GetNumber(ip);

        System.out.println("Process: ");
        ob.SumNum();

        System.out.println("Sum of the digits: ");
        ob.Display();

        ip.close();

    }
}
