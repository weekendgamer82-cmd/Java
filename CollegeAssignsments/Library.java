import java.util.Scanner;

public class Library {
    static int Total=0;
    String Title;
    String Author;

    Library(){
        Title="";
        Author="";
    }

    Library(String Title, String Author){
        Total++;
        this.Title=Title;
        this.Author=Author;
    }

    void Display(){
        System.out.println("Author "+ Author);
        System.out.println("Title "+ Title);
    }
    public static void main(String[] args) {
        Scanner ip=new Scanner(System.in);
        System.out.println("Enter the number of books: ");
        int N=ip.nextInt();
        ip.nextLine();
        
        Library[] obj=new Library[N];

        for(int i=0; i<N; i++){
            System.out.println("Enter the title: ");
            String Title=ip.nextLine();


            System.out.println("Enter the author: ");
            String Author=ip.nextLine();

            obj[i]=new Library(Title, Author);
        }

        System.out.println("The books: ");
        for(int i=0; i<N; i++){
            obj[i].Display();
            System.out.println();
        }
        
        System.out.println("Total number of books: "+ Library.Total);

        ip.close();
    }

}
