package day2;

import java.util.Scanner;

public class Calender {
    public static void main(String[] args) {
        Month m = Month.MAR;
        Date d = new Date(23,m,2026);
        Date d1 = new Date(2, Month.JAN, 2026);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month (3 letters) : ");
        String month = sc.next();
        
        Month mm = Month.valueOf(month.toUpperCase());
        Date d2 = new Date(31, mm, 2026);
        
        System.out.println(d);
        System.out.println(d1);
        System.out.println(d2);
        sc.close();
    }
}
