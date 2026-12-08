import java.util.Scanner;
public class XorY {
    int X;
    int Y;

    void GetVals(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value of X: ");
        X= input.nextInt();

        System.out.println("Enter the value of Y:");
        Y= input.nextInt();

        input.close();
    }

    void CheckVals(){
        if(X>Y){
            System.out.println("X is greater than Y");
        }else if(Y>X){
            System.out.println("Y is greater than X");
        }else{
            System.out.println("X is equal to Y");
        }
    }

    void Display(){
        System.out.println("Value of X: " + X);
        System.out.println("Value of Y: " + Y);
    }

    public static void main(String[] args){
        XorY obj = new XorY();
        obj.GetVals();
        obj.Display();
        obj.CheckVals();
    }
}
