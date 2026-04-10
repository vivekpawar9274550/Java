package day3;

import java.util.Scanner;

import day2.Month;

public class PayrollInterface {

    static Scanner sc = new Scanner(System.in);

    public static void showTax(TaxPayer payer){
        System.out.print("Enter month (3 letters) : ");
        String m = sc.next();
        Month month = Month.valueOf(m.toUpperCase());
        System.out.println("Tax for " + month + " : " + payer.calculateTax());
    }


    public double calculateGross() {
        return calculateGross() - calculateTax();
    }

    public double calculateNet(){
        // double tax = this.calculateGross() * 0.2;
        return calculateGross() - calculateTax();
    }

    public double calculateTax() {
        return calculateGross() * 0.2;
    }

    
}
