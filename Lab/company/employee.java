package company;

public class employee {
    public String Name;
    private double salary;
    int employeeId;
    protected String department;

    public void getSalary(double salary){
        this.salary = salary;
    }
    public void getID(int employeeId){
        this.employeeId = employeeId;
    }
    public void getdp(String department){
        this.department = department;
    }
    public void displayAll(){

        System.out.println(Name);
        System.out.println(salary);
        System.out.println(employeeId);
        System.out.println(department);

    }

}
