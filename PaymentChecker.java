import java.util.Scanner;

class UserDefinedException extends Exception {
    public UserDefinedException(String message){
        super(message);
    }
}

public class PaymentChecker{
    static void CheckPayment(int amount) throws UserDefinedException{
        if(amount <= 0 || amount > 100000){
            throw new UserDefinedException("Payment amount is out of allowed range (1 - 100000).");
        }else{
            System.out.println("Payment of " + amount + " processed successfully.");
        }
    }
        

    public static void main(String[] args) {
        Scanner amt= new Scanner(System.in);

        System.out.println("Enter the amount to be paid: ");
        int amount= amt.nextInt();

        try {
            CheckPayment(amount);
        } catch (UserDefinedException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            amt.close();
        }
    }
}
