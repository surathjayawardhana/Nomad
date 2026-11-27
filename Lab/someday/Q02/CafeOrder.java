package Q02;

public class CafeOrder {
    private String itemName;
    private double unitPrice;
    private int quantity;
    private double total;

    public CafeOrder(String itemName, double unitPrice) {
        this.itemName= itemName;
        this.unitPrice = unitPrice; 
        this.quantity= 1;
    }

    public CafeOrder(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
        this.total = this.unitPrice * this.quantity;
    }
    
    public void printBill() {
        System.out.println("Item Name: " + itemName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total: Rs. " + total);
        System.out.println();
    }
}

