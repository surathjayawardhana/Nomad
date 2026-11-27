public class HelloWorld{
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}

class Shop {

    public void displayShopName(){
        System.out.println("Welcome to Green Book Shop");
    }    

    public void displayItem(String item, double price){
        System.out.print("Item: "+ item);
        System.out.println("price is:   "+ price);
    }    

    public double getDiscountRate(){
        return 10.00;
    }    

    public void calculateTotal(double price, int quantity){
       
       Double total = price*quantity;
       Double discount = total*getDiscountRate()/100;
       Double netamount = total-discount;
    
       System.out.println("Total    :"+ "Rs. "+ total);
       System.out.println("Discont    :"+ "Rs. "+ discount);
       System.out.println("Net Amount    :"+ "Rs. "+ netamount);

    }    
    public static void main(String[] args){
        Shop sp = new Shop();

        sp.displayShopName();
        sp.displayItem("OOP With JAVA: ", 1000);
        sp.calculateTotal(1000, 10);
    }
    
}

class TemperatureConverter{

    public void printTitle(){
        System.out.println("=== Temperature Converter ===");
    }

    public void printCelsius(double celsius){
        System.out.println("Temperature in Celsius: "+celsius);
    }

    public void getFreezingPoint(double celsius){
        double Fahrenheit = (celsius*9/5)+32;
        System.out.println("Temperature in Fahrenheit: "+ Fahrenheit);
    }

    public static void main(String[] args) {
        TemperatureConverter tc =new TemperatureConverter();
        tc.printTitle();
        tc.printCelsius(0);
        tc.getFreezingPoint(0);
    }

    
}

class Book{
    String title;
    String author;
    double price;

    public Book(){
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0.0;
    }

    public Book(String title, String author,double price){
        this.title = title;
        this.author =author;
        this.price = price;

    }

    public void displayDetails(){
        System.out.println("Title:  "+ title);
        System.out.println("Author: "+ author);
        System.out.println("Price:  "+ price);
    }

    public static void main(String[] args){

        Book b1 = new Book();
        b1.title = "Song Of Ice And Fire";
        b1.author = "Groger R.R. Martin";
        b1.price = 7500;
        b1.displayDetails();

        Book b2 = new Book();
        b2.displayDetails();
        

    }

}

class AccessModifiersExample {
private int number = 10;

public void displayNumber() {
    System.out.println(number);
}
public static void main(String[] args) {
    AccessModifiersExample example = new AccessModifiersExample();
    example.number = 20;
    example.displayNumber();
}
}
