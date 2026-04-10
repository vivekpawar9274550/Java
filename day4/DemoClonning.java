package day4;

import day3.Date;

public class DemoClonning {
    public static void main(String[] args) throws CloneNotSupportedException {
        Car c1 = new Car("Honda", "City", 2000, new Date(1,"Jan", 2022));

        Car c2 = c1; // Shallow copy - coppiny the reference (change in org object makes change in copppied object)

        Car c3 = new Car(c1.getMake(),c1.getModel(),c1.getPrice(), new Date(c1.getManDate().getDay(), c1.getManDate().getMonth(), c1.getManDate().getYear()));    // Deep copy

        Car c4 = (Car) c1.clone() ;

        System.out.println("Original :");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);

        c1.setPrice(1000);
        // c1.setManDate(new Date(2, "Jan", 2022));
        c1.getManDate().setDay(2);

        System.out.println("Updated");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println(c4);
    }
}
