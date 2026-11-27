package Day 09;

public class SavingAcc extends BankAcc {
    
    
    @Override 
    double calculateIntrest(){
        return (Balance* 0.05);
    }
}
