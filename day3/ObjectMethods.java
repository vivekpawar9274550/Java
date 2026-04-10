package day3;

public class ObjectMethods {
    public static void main(String[] args) {
        Date d1 = new Date(1,"Jan",2026);
        Date d2 = new Date(1,"Jan",2026);
        
        if (d1.equals(d2)) {
            System.out.println("Equal");
        }
        else{
            System.out.println("False");
        }
        System.out.println(d1.hashCode());
        System.out.println(d2.hashCode());
    }
}