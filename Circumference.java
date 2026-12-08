import java.util.Scanner;

public class Circumference {
    float radius;
    float circumference;

    void CalCircumference(float radius){
        circumference = 2 * 22f/7 * radius;
    }

    void Display(){
        System.out.println("Radius: " + radius);
        System.out.println("Circumference: " + circumference);
    }

    void GetRadius(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle:");
        radius = sc.nextFloat();

        sc.close();
    }

    public static void main(String[] args){
        Circumference circle = new Circumference();
        circle.GetRadius();
        circle.CalCircumference(circle.radius);
        circle.Display();
    }
}
