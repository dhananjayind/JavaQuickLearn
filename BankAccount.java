import java.util.Scanner;

public class BankAccount{
    private int Balance = 10000;
    public void deposit(int depositAmount){
        System.out.println(" Deposited successfully");
        Balance = Balance + depositAmount;
        System.out.println(" Available Balance : " + Balance);
    }

    public void withdraw(int withdrawAmount){
        System.out.println(" Withdraw successfully");
        Balance = Balance - withdrawAmount;
        System.out.println(" Available Balance : " + Balance);
    }

    public void availableBalance(){
        System.out.println(" Available Balance in Account is : " + Balance);
    }


    public static void main(String[] args){
        Scanner ScannerInput = new Scanner(System.in);
        System.out.println(" Enter the amount to deposit:");
        int depositAmount = ScannerInput.nextInt();
        BankAccount BA =new BankAccount();
        BA.deposit(depositAmount);

        System.out.println(" Enter the amout to withdraw");
        int withdrawAmount =ScannerInput.nextInt();
        BA.withdraw(withdrawAmount);

        BA.availableBalance();

        ScannerInput.close();
    }
}