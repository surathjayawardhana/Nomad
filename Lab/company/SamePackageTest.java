package company;
/**
 * SamePackageTest
 */
public class SamePackageTest {
    public static void main(String[] args) {
        employee em = new employee();
        em.Name = "Nimal";
        em.getSalary(85000.00);
        em.employeeId = 101;
        em.department = "IT";

        em.displayAll();      
    }
}