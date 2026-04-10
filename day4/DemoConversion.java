package day4;

public class DemoConversion {
    public static void main(String[] args) {
        int i = 10;
        Integer j = Integer.valueOf(i); // primitive to object
        int k = j.intValue(); //object to primitive

        System.out.println(i);
        System.out.println(j);
        System.out.println(k);

        //After java 5
        int x = 20;
        Integer y= x; //auto boxing

        int z = y; //auto unboxing

        System.out.println(x);
        System.out.println(y);
        System.out.println(z);

        // String parsing
        String n = "30";
        int m = Integer.parseInt(n);
        System.out.println(m);

        Integer p = Integer.valueOf(n);
        System.out.println(p);
    }
}
