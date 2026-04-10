package day2;

public class Manager extends SalariedEmployee{
    protected double allowance;

    public Manager(int empId, String name, double basic, double allowance) {
        super(empId, name, basic);
        this.allowance = allowance;
    }
    
    @Override
    public double calculateGross() {
        return super.calculateGross() + allowance;
    }

    public double calculateTax(){
        return super.calculateGross() * 0.3;
    }
}
