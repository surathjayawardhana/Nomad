package cal;

public class CalculatorApp {
    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        c1.add(5, 25);
        c1.add(50.6, 078.9);
        c1.add(1, 3, 12);
        c1.add("Hello", "World");
    }
}
