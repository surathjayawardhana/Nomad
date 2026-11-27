package lab_1.java;

public class Shop{

    public void playShopName(){
        System.out.println("Welcome to Green Book Shop");
    }
    public void displayItem(String item, double price){

        System.out.println("Name : "+item+"\n"+"Price : "+ price);
    }
    public double getDiscountRate(){
        return 10.0;
    }
    public double calculateTotal(double price, int quantity){
        double x = price*quantity;
        return x;
    }

    public static void main(String[] args) {
        Shop s1 =new Shop();
        s1.playShopName();
        s1.displayItem("Ope", 1000);
        System.out.println(s1.getDiscountRate());
        System.out.println(s1.calculateTotal(1500,5));
    }
}
