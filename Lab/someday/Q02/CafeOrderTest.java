package Q02;

public class CafeOrderTest {
 
    public static void main(String[] args) {
        CafeOrder c1 =new CafeOrder("Arabica", 1500);
        c1.printBill();

        CafeOrder c2 =new CafeOrder("espresso", 3,1200);
        c2.printBill();

    }
}
