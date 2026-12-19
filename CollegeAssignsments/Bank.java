public class Bank {
    String AccountHolderName;
    int AccountNo, IBal;

    Bank(){
        AccountHolderName="";
        AccountNo=0;
        IBal=0;
    }

    Bank(String AccountHolderName, int AccountNo){
        this.AccountHolderName=AccountHolderName;
        this.AccountNo=AccountNo;
    }

    Bank(String AccountHolderName, int AccountNo, int IBal){
        this.AccountHolderName=AccountHolderName;
        this.AccountNo=AccountNo;
        this.IBal=IBal;
    }

    public String toString() {
    return "Account Holder: " + AccountHolderName +
           "\nAccount Number: " + AccountNo +
           "\nInitial Balance: " + IBal +
           "\n"; 
    }

    public static void main(String[] args) {
        System.out.println("Testing more constructor overloading: ");
        Bank B1=new Bank();
        Bank B2=new Bank("Robert ", 21);
        Bank B3=new Bank("Alex", 455, 100000);

        System.out.println(B1);
        System.out.println(B2);
        System.out.println(B3);
    }
}
