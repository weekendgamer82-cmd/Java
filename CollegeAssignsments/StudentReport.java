public class StudentReport {
    String Name;
    String Grade;
    Double GPA;

    StudentReport(){
        Name="";
        Grade="";
        GPA=0.0;
    }

    StudentReport(String Name){
        this.Name=Name;
        this.Grade="";
        this.GPA=0.0;
    }

    StudentReport(String Name, String Grade){
        this.Name=Name;
        this.Grade=Grade;
    }

    StudentReport(String Name, String Grade, Double GPA){
        this.Name=Name;
        this.Grade=Grade;
        this.GPA=GPA;
    }

    public String toString(){
        return "Name: "+Name+
        "\nGrade: "+Grade+
        "\nGPA: "+GPA+
        "\n";
    }

    public static void main(String[] args) {
        StudentReport S1=new StudentReport("Arnold");
        StudentReport S2=new StudentReport("Bronny", "B+");
        StudentReport S3=new StudentReport("Charlie", "C-", 8.1);

        System.out.println(S1);
        System.out.println(S2);
        System.out.println(S3);
    }

}
