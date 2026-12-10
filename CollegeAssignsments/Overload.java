import java.util.Scanner;

class Overload{

    void max(int a, int b){
        if(a>b){
            System.out.println("Max is: "+a);
        }
        else{
            System.out.println("Max is: "+b);
        }
    }

    void max(double c, double d, double e){
        if(c>d && c>e){
            System.out.println("Max is: "+c);
        }else if(d>e && d>c){
            System.out.println("Max is: "+d);
        }else{
            System.out.println("Max is: "+e);
        }
    }

    public static void main(String[] args) {
        Scanner ip=new Scanner(System.in);
        Overload res=new Overload();
        
        System.out.println("Porgram to use function overload:");
        System.out.println("Enter A:");
        int a=ip.nextInt();
        System.out.println("Enter B:");
        int b=ip.nextInt();

        
        System.out.println("Enter C:");
        double c=ip.nextDouble();
        System.out.println("Enter D:");
        double d=ip.nextDouble();
        System.out.println("Enter E");
        double e=ip.nextDouble();

        System.out.println("Integers: ");
        res.max(a, b);

        System.out.println("Double: ");
        res.max(c, d, e);

        ip.close();
        
    }
}