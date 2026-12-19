import java.util.Scanner;

public class ShapesOverload {
    float Radius, Length, Width, Base, Height;
    int Opt;
    double Res;

    double AreaCalc(double Radius){
        double AreaCir;
        AreaCir=(22.0/7.0)*Radius*Radius;
        return AreaCir;
    }

    double AreaCalc(double Length, double Width){
        double AreaRect;
        AreaRect=Length*Width;
        return AreaRect;
    }

    double AreaCalc(double Base, float Height){
        double AreaTri;
        AreaTri=(1.0/2.0)*Base*Height;
        return AreaTri;
    }

    public void main(String[] args) {
        Scanner ip=new Scanner(System.in);
        System.out.println("Program to calculate the area of different shapes: ");
        System.out.println("1.Circle: ");
        System.out.println("2.Rectangle: ");
        System.out.println("3.Triangle: ");
        System.out.println("Enter an option: ");
        Opt=ip.nextInt();

        switch (Opt) {
            case 1:
                System.out.println("Circle: ");
                System.out.println("Radius: ");
                Radius=ip.nextFloat();
                Res=AreaCalc(Radius);
                System.out.println("Area: "+ Res);
                break;

            case 2:
                System.out.println("Reactangle: ");
                System.err.println("Enter the length and breath: ");
                Length=ip.nextFloat();
                Width=ip.nextFloat();
                Res=AreaCalc(Length, Width);
                System.out.println("Area: "+ Res);
                break;
            
            case 3:
                System.out.println("Triangle: ");
                System.out.println("Enter the height and base: ");
                Base=ip.nextFloat();
                Height=ip.nextFloat();
                Res=AreaCalc(Base, Height);
                System.out.println("Area: " +Res);

            case 4:
                System.out.println("Exit");
                break;

            default:
                System.out.println("Invalid option entered.");
        }
        ip.close();
    }
}
