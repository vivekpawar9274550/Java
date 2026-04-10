package day2;

public class TestInheritance {
    public static void main(String[] args) {
        SalariedEmployee se = new SalariedEmployee(10, "ABC", 1000);
        System.out.println(se);    
        System.out.println("Gross salary : " + se.calculateGross());
        System.out.println("Net salary : " + se.calculateNet());

        Manager me = new Manager(20, "PQR", 2000, 200);
        System.out.println(me);
        System.out.println("Gross salary : " + me.calculateGross());
        System.out.println("Net salary : " + me.calculateNet());

        WageEmployee we = new WageEmployee(30, "XYZ", 500, 10);
        System.out.println(we);
        System.out.println("Gross salary : " + we.calculateGross());
    }
    
}
