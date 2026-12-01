import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args){
        Scanner num= new Scanner(System.in);
        System.out.println("Program to display multiplication tables of a number:");
        System.out.println("Enter the limit:");
        int Limit=num.nextInt();
        System.out.println("Enter the number for which you want to display the multiplication tables:");
        int number=num.nextInt();
        
        int i=1;

        for(i=1; i<=Limit; i++){
            System.out.println(number + " X " + i + " = " + (number*i));
        }

        num.close();
    }
}
