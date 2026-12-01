import java.util.Scanner;

public class EvenOddCount {
    public static void main(String[] args){
        Scanner num=new Scanner(System.in);
        System.out.println("Program to count the number of even and odd numbers and find their sums:");
        System.out.println("Enter the number of integers you want to enter:");
        int n=num.nextInt();

        int evencount=0;
        int oddcount=0;
        int evensum=0;
        int oddsum=0;

        System.out.println("Enter the integers: ");
        for(int i=1; i<=n ;i++){
            int number=num.nextInt();
            
            if (number%2==0){
                evencount++;
                evensum+=number;
            }else{
                oddcount++;
                oddsum+=number;
            }

        }

        System.out.println("Number of even numbers: " + evencount);
        System.out.println("Sum of even numbers: " + evensum);
        System.out.println("Number of odd numbers: " + oddcount);
        System.out.println("Sum of odd numbers: " + oddsum);

        num.close();
    }
}
