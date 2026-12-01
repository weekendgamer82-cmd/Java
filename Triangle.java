import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {

        Scanner limit= new Scanner(System.in);

        System.out.println("Program to print a pattern triangle:");
        System.out.println("Enter the number of rows: ");

        int rows = limit.nextInt();

        for (int i=1; i<=rows; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
        
        limit.close();
    }
}