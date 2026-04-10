package day1;

public class Calender {
    public static void main(String[] args) {

        int i = 10;

        Date d1 = new Date();
        d1.setDate(30,"Mar", 2026);
        // Date d2 = d1;
        d1.displayDate();
        // d2.displayDate();

        Date d3 = new Date(1,"Feb", 2026);
        System.out.println(i);
        System.out.println(d3);

        // Date d4 = new Date();
    }
}
