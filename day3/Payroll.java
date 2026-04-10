package day3;

import java.util.Scanner;

import day2.Employee;
import day2.Month;
import day2.SalariedEmployee;

public class Payroll {

    static Scanner sc = new Scanner(System.in);

    public static void showGross(Employee e){
        System.out.print("Enter month (3 letters)(Gross) : ");
        String m = sc.next();
        Month month = Month.valueOf(m.toUpperCase());
        System.out.println("Gross Salary for " + month + " : " + e.calculateGross());
    }

    public static void showNet(SalariedEmployee e){
        System.out.print("Enter month (3 letters)(Net) : ");
        String m = sc.next();
        Month month = Month.valueOf(m.toUpperCase());
        System.out.println("Net Salary for " + month + " : " + e.calculateNet());
    }
    
}
