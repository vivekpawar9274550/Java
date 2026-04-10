package day2;

import day3.TaxPayer;

public class SalariedEmployee extends Employee implements TaxPayer{
    protected double basic;
    
    public SalariedEmployee(int empId, String name, double basic) {
        super(empId, name);
        this.basic = basic;
    }

    @Override
    public double calculateGross(){
        double hra = basic*0.4;
        double da = basic * 0.12;
        return basic+hra+da;
    }
    
    public double calculateNet(){
        double tax = this.calculateGross() * 0.2;
        return calculateGross() - tax;
    }

    public double calculateTax(){
        return calculateGross()*0.2;
    }
}
