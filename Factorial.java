import java.util.Scanner;

public class Factorial {
    float number;
    float fact;

    void GetNumber(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the limit:");
        number = sc.nextFloat();
        sc.close();
    }

    void CalcFact(){
        fact=1;
        int i=1;
        while(i <= number){
            fact= fact * i;
            i++;
        }
    }

    void Display(){
        System.out.println("The factorial of " + number + " is: " + fact);
    }

    public static void main(String[] args){
        Factorial obj = new Factorial();
        obj.GetNumber();
        obj.CalcFact();
        obj.Display();
    }
}
