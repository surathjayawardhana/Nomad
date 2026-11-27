package pack2;

public class my3 {

    String customerName;
    String foodItem;
    double unitPrice;
    int quantity;

    // 1. Non-parameterized, non-return method
    public void displayOrder() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Food Item: " + foodItem);
        System.out.println("Unit Price: Rs. " + unitPrice);
        System.out.println("Quantity: " + quantity);
    }

    // 2. Parameterized, non-return method
    public void updateQuantity(int newQuantity) {
        quantity = newQuantity;
    }

    // 3. Non-parameterized, return method
    public double calculateSubtotal() {
        return unitPrice * quantity;
    }

    // 4. Parameterized, return method
    public double calculateFinalTotal(double discountPercentage) {
        double subtotal = calculateSubtotal();
        double discount = subtotal * discountPercentage / 100;
        return subtotal - discount;
    }

    public static void main(String[] args) {

        // Create an object
        my3 order = new my3();

        // Assign values
        order.customerName = "Surath";
        order.foodItem = "Pizza";
        order.unitPrice = 1500.00;
        order.quantity = 2;

        // Call the displayOrder() method
        System.out.println("=== Original Order ===");
        order.displayOrder();

        // Call updateQuantity()
        order.updateQuantity(3);

        // Display updated order
        System.out.println("\n=== Updated Order ===");
        order.displayOrder();

        // Call calculateSubtotal()
        double subtotal = order.calculateSubtotal();
        System.out.println("Subtotal: Rs. " + subtotal);

        // Call calculateFinalTotal()
        double finalTotal = order.calculateFinalTotal(10);
        System.out.println("Final Total (10% discount): Rs. " + finalTotal);
    }
}
