package day3;

import day2.Employee;
import day2.Manager;
import day2.SalariedEmployee;

public class User {
    public static void main(String[] args) {
        SalariedEmployee se = new SalariedEmployee(111, "AAA", 10000);
        Payroll.showGross(se);
        Payroll.showNet(se);
        /*
         *  Up-Casting: super class reference to sub classes 
         */
        Employee e = new Manager(5656, "ppp", 20000, 1000);
        e.calculateGross();
        // e.calculateNet(); // we cant use calculateNet with Employee object e as Employee class doesnt have calculateNet method.
        // calculateNet method is in SalariedEmployee class, so we down-cast the object e to salariedEmployee class into object s
        /*
         *  Down-casting : while invoking specific behavior in sub classes downcasrion s needed - explicit 
         */
        System.out.println("Down-casting");
        SalariedEmployee s = (SalariedEmployee) e;
        s.calculateNet();
        System.out.println(s);

        Employee [] employees = new Employee[2];
        employees[0] = new SalariedEmployee(450, "sss", 50000);
        employees[1] = new Manager(7867, "mmm", 90000, 250000);

        for(Employee emp : employees){
            Payroll.showGross(emp);
            if(emp instanceof SalariedEmployee){
                Payroll.showNet((SalariedEmployee)emp);
                System.out.println(emp);
            }
        }
    }
}