package q01;

public class BillCalculator {

    public  double calculateBill(double price){
        double x = price;
        System.out.println(x);
        return x;
    }

    public double calculateBill(double price, int quantity){
        double y = price*quantity;
        System.out.println(y);
        return y;
    }
    

    public  double calculateBill(double price, int quantity, double discountPercentage){
        double z = (price*quantity)-(price*discountPercentage);
        System.out.println(z);
        return z;
    }
}
