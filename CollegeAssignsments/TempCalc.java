import java.util.Scanner;

class TempCalc{
    float F, C;
    int choice;

    void CtoF(){
        F=(9f/5)*C+32;
        System.out.println("Temperature in Fahrenheit: "+F);
    }

    void FtoC(){
        C=(5f/9)*(F-32);
        System.out.println("Temperature in Celsius: "+C);
    }

    public static void main(String args[]){
        TempCalc obj=new TempCalc();
        Scanner ip=new Scanner(System.in);

        System.out.println("Program to calc temp:");
        System.out.println("Choose what you want to convert: \n1.Celcius to Fahrenheit \n2.Fahrenherit to Celcius");
        obj.choice=ip.nextInt();

        if(obj.choice == 1){
            System.out.println("Enter temperature in celcius: ");
            obj.C=ip.nextFloat();
            obj.CtoF();
        }
        else if(obj.choice == 2){
            System.out.println("Enter temperature in fahrenheit: ");
            obj.F=ip.nextFloat();
            obj.FtoC();
        }
        else{
            System.out.println("Invalid choice");
        }

        ip.close();
    }

}