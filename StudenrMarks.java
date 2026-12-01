import java.util.Scanner;

public class StudenrMarks {
    public static void main(String[] args) {
        Scanner Marks= new Scanner(System.in); 
        System.out.println("Marks calculator:");
        System.out.println("Enter the marks of three subjects:");
        int MK1=Marks.nextInt();
        int MK2=Marks.nextInt();
        int MK3=Marks.nextInt();
        int clas=0;
        int grade=0;

        int Total=MK1+MK2+MK3;
        float Avg=Total/3.0f;

        if (MK1>=35 && MK2>=35 && MK3>=35 && Avg>=40){
            if (Avg>=75){
                clas=1;
                 grade=1;
            }else if(Avg>=60 && Avg<75){
                 clas=2;
                 grade=2;
            }else if(Avg>=50 && Avg<60){
                 clas=3;
                 grade=3;
            }else if(Avg>=40 && Avg<50){
                 clas=4;
                 grade=4;
            }else{
                 clas=5;
                 grade=5;
            }

            System.out.println("Total marks:" + Total);
            System.out.println("Average marks:" + Avg);
            
            if (clas==1 && grade==1){
                System.out.println("A, You have passed with Distinction");
            }else if(clas==2 && grade==2){
                System.out.println("B, You have passed with First Class");
            }else if(clas==3 && grade==3){
                System.out.println("C, You have passed with Second Class");
            }else{
                System.out.println("D, You have passed with Third Class");
            } 
        }else{
            System.out.println("You have failed.");
        }
        Marks.close();
    }
}
