import java.util.Scanner;

public class TestingJava {
   
    public static void main(String[] args) { 

        Scanner Num= new Scanner(System.in);
        System.out.print("Enter Three numbers: ");
        
        int a=Num.nextInt();
        int b=Num.nextInt();
        

        int c=a+b;
        
        if (a % 2 == 0) {
            System.out.print(a +" is even \n");
        }else{
            System.out.print(a + " is odd \n");
        }
        
        System.out.print("Sum of a and b is " +c);
    
        Num.close();
    }
}