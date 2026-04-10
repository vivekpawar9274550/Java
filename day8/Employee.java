package day8;

import java.io.Serializable;

public class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    private int empid;
    private String name;
    // private transient double salary;
    private double salary;
    private String department;
    
    public Employee(int empid, String name, double salary, String department) {
        this.empid = empid;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee [empid=" + empid + ", name=" + name + ", salary=" + salary + ", department=" + department
                + "]";
    }
    
}
