package day2;

public class WageEmployee extends Employee{
    protected double wage, hrs;

    public WageEmployee(int empId, String name, double wage, double hrs) {
        super(empId, name);
        this.wage = wage;
        this.hrs = hrs;
    }

    @Override
    public double calculateGross() {
        double total_wage = wage*hrs;
        return total_wage;
    }
}
