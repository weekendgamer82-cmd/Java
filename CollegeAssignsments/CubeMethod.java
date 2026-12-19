import java.util.Scanner;

public class CubeMethod {
    float Side;
    double Vol;

    void GetDetails(Scanner ip){
        System.out.println("Enter the side: ");
        Side=ip.nextFloat();
    }

    double CalculateVolume(float Side){
        Vol=Side*Side*Side;
        return Vol;
    }

    public static void main(String[] args) {
        Scanner ip=new Scanner(System.in);
        CubeMethod obj=new CubeMethod();
        System.out.println("Program to calculate the volume of the cube: ");
        obj.GetDetails(ip);

        System.out.println("The vol of the cube is: ");
        double Res=obj.CalculateVolume(obj.Side);
        System.out.println("The volume is "+ Res);
    }
}
