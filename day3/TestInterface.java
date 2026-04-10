package day3;

import day2.Manager;
import day2.SalariedEmployee;

public class TestInterface {
    public static void main(String[] args) {
        SalariedEmployee se = new SalariedEmployee(10, "ABC", 1000);
        Manager me = new Manager(20, "PQR", 2000, 200);
        Consultant c = new Consultant();

        PayrollInterface.showTax(se);
        PayrollInterface.showTax(me);
        PayrollInterface.showTax(c);
    }
}
