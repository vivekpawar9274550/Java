package day2;

public abstract class Employee {
    protected int empId;
    protected String name;
    
    public Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }
    public abstract double calculateGross();
    
    public String toString() {
        return "Employee Details : Employee Id = " + empId + " ,Employee name = " + name;
    }
}
