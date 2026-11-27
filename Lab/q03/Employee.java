package q03;

public class Employee {
    String name;
    double baseSalary;




    public Employee(){
        this.name = "";
        this.baseSalary = 0.0;  
    }

    public Employee(String name , double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }




    public String getter() {
        return name;
    }

    public void setter(String name) {
        this.name = name;
    }

    public double salarygetter(){
        return baseSalary;
    }




    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }




    public double calculateSalary(){
        return baseSalary;
    }

    public double calculateSalary(int overtimeHours){
        return baseSalary -(overtimeHours*500);
    }
}
