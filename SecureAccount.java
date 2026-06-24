

public class SecureAccount{
    private double balance;


    public double getBalance(){
        return balance;
    } 

    public void deposit(double depositAmount){
        balance = balance + depositAmount;
    }

    public void withdraw(double withdrawAmount){
        balance = balance - withdrawAmount;
    }


    public static void main(String[] args){
        SecureAccount ScAccount = new SecureAccount();
        ScAccount.deposit(100050.50);
        System.out.println(" Available Balance : " + ScAccount.getBalance());

        ScAccount.withdraw(2570.37);
        System.out.println(" Available Balance : " + ScAccount.getBalance());
    }
}