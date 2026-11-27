package q01;

public class BillApp {
    public static void main(String[] args) {
        BillCalculator b1 = new BillCalculator();
        BillCalculator b2 = new BillCalculator();
        BillCalculator b3 = new BillCalculator();

        b1.calculateBill(500);
        b2.calculateBill(500, 5);
        b3.calculateBill(500, 12, 0.05);
    }
    
}