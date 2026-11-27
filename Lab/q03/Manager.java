package q03;

public class Manager extends Employee {
    private double bonus;
    public Manager(String name, double baseSalary, double bonus) {
        setter(name);
        setBaseSalary(baseSalary);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public double calculateSalary() {
        return salarygetter() + getBonus();
    }
}
