import java.util.Scanner;

public class House {
    int Size;
    String Color;
    int Cost;

    void getDetails(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size in square feet: ");
        Size=sc.nextInt();
        sc.nextLine();
        
        System.out.println("Enter the color of the house: ");
        Color=sc.nextLine();
        System.out.println("Enter the cost of the house: ");
        Cost=sc.nextInt();

         sc.close();
    }

    void DisplayDetails(){
        System.out.println("Size of the house: " + Size + " sq ft");
        System.out.println("Color of the house: " + Color);
        System.out.println("Cost of the house: $" + Cost);
    }

    public static void main(String[] args){
        House house = new House();
        house.getDetails();
        house.DisplayDetails();

       
    }
}
