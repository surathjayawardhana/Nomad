package Day 09;

public class BankAcc {
    protected double Balance;

    void deposit(double amount){
        Balance = Balance+ amount;
    }
    
    void withdraw(double amount){
        Balance = Balance- amount ;
    }
}
