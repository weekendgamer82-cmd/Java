import java.util.Scanner;

public class Primes {
    public static void main(String[] args){
        Scanner num= new Scanner(System.in);
        System.out.println("Program to check if the entered number is prime or not: ");
        System.out.println("Enter a number: ");
        int number=num.nextInt();

        int flag=0;

        if (number == 0 || number == 1 || number < 0){
            System.out.println("The number is 1 or 0 or a negative number and is not prime");
        }else if(number == 2){
            System.out.println("The number is prime");
        }else{
            for (int i=2; i<=number/2; i++){
                if (number%i==0){
                    flag=1;
                    break;
                }

            if (flag==1){
                System.out.println("The number is not prime");
            }else{
                System.out.println("The number is prime");
            }
        }
        }

        

        num.close();
    }

}
