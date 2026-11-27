package q03;

public class PayrollApp {
    public static void main(String[] args) {

        System.out.println();

        Employee employee = new Employee("Kamal", 50000.00);

        System.out.println("Employee name: " + employee.getter());
        System.out.printf("Employee salary: Rs. %.2f%n", employee.calculateSalary());

        System.out.println();




        Employee manager = new Manager("Nimal", 80000.00, 15000.00);

        System.out.println("Employee name: " + manager.getter());
        System.out.printf("Manager salary: Rs. %.2f%n", manager.calculateSalary());

        System.out.println();

        
        System.out.printf("Employee salary with 10 overtime hours: Rs. %.2f%n",
        employee.calculateSalary(10));
        System.out.println();

    }
    
}
