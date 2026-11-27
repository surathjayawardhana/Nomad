package p2k;

public class AccessModifiersExample {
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
    
