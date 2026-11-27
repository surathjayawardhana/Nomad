class Calculator{
    public static void main(String[] args) {
        Calculator obj1 = new Calculator();
        obj1.addnumbers();
        obj1.subnumbers(50,8);
        obj1.subnumbers(1250,18);

    }
    
    public static void addnumbers() {
        int num1 = 10;
        int num2 = 15;
        int total = num1+num2;
        System.out.println(total);
    }

    public static void subnumbers(int num1,int num2) {
        int total = num1-num2;
        System.out.println(total);
        
    }
}

