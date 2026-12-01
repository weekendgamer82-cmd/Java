import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args){
            Scanner num = new Scanner(System.in);
            System.out.print("Program to check if the number is even or odd and if it also a positive or negative integer: \n");
            System.out.print("Enter a number: \n");

            int number=num.nextInt();

            if (number%2==0){
                System.out.print("The number is even \n");
            }else{
                System.out.print("The number is odd \n");
            }

            if (number==0){
                System.out.print("The number is zero \n");
            }else if (number>0){
                System.out.print("The number is positive \n");
            }else{
                System.out.print("The number is negative \n");
            }

            num.close();
    }
}


