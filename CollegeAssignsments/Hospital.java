public class Hospital {
    String PatientID, PatientName;
    int Age;
    static String HospitalName="Manipal Hospital";

    Hospital(){
        PatientID="";
        PatientName="";
        Age=0;
    }

    Hospital(String PatientID, String PatientName, int Age){
        this.PatientID=PatientID;
        this.PatientName=PatientName;
        this.Age=Age;
    }

    void Display(){
        System.out.println("Patient ID: "+ PatientID);
        System.out.println("Patient Name: "+ PatientName);
        System.out.println("Age: "+ Age);
        System.out.println("Hospital name: "+ HospitalName);
    }

    public static void main(String[] args) {
        Hospital P0=new Hospital();
        Hospital P1=new Hospital("CT7567", "Rex", 22);
        Hospital P2=new Hospital("CC3636", "Wolff", 32);
        Hospital P3=new Hospital("CC2224", "Cody", 21);

        System.out.println("The default: ");
        P0.Display();

        System.out.println("The details: ");
        
        P1.Display();
        System.out.println();

        P2.Display();
        System.out.println();

        P3.Display();
        System.out.println();
    }
}
