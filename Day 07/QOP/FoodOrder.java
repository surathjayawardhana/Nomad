package QOP;

    public class FoodOrder {

        String customerName;
        String foodItem;
        Double unitPrice;
        int quantity;
        public static void main(String[] args) {
            FoodOrder order = new FoodOrder();
            order.displayOrder();
        }
        public void displayOrder(){

            customerName = "malith";
            foodItem = "apple";
            unitPrice = 50.00;
            quantity = 3;

            System.out.println("customer Name = "+ customerName);
            System.out.println("food Item = " + foodItem);
            System.out.println("unit Price = "+ unitPrice);
            System.out.println("Quantity = "+ quantity+"\n");
            System.out.println("Full Bill = " + (quantity*unitPrice));
        }


    }


    
