package test;
import company.employee;
public class OtherPackageTest {

    public static void main(String[] args) {
        employee em = new employee();
        em.Name = "Nimal";
        em.getSalary(85000.00);
        em.getID(101);
        em.getdp("IT");

        em.displayAll();      
    }
    
}
