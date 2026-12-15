import java.util.Scanner;

class MethodOverload{
    int a, b, ResI;
    float c, d, ResF;


    int SumNums(int a, int b){
        return a+b;
    }

    float SumNums(float c, float d){
        return c+d;
    }

    void Default(){
        System.out.println("There are no numbers: \n");
    }

    void GetNumbers(Scanner ip){
        
        System.out.println("Enter the integers: ");
        a=ip.nextInt();
        b=ip.nextInt();

        System.out.println("Enter the decimals: ");
        c=ip.nextFloat();
        d=ip.nextFloat();

    }

    void Display(){
        System.out.println("The answer: ");
        if (a==0 && b==0 && c==0 && d==0){
            Default();
        }

        System.out.println("The sum of 2 integers: "+SumNums(a, b));
        System.out.println("The sum of two floats: "+SumNums(c, d));
    }

    public static void main(String[] args){
        MethodOverload fop=new MethodOverload();
        Scanner ip=new Scanner(System.in);
        System.out.println("Program to test method overloading.");
        System.out.println("Input:");
        fop.GetNumbers(ip);
        
        System.out.println("Display: ");
        fop.Display();
        ip.close();
    }
}