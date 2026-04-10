package day1;

public class Math {

    public static int addition(int a, int b){
        return a+b;
    }

    public static int addition(int a, int b, int c){
        return a+b+c;
    }

    public static float addition(int a, float b){
        return a+b;
    }

    public static float addition(float a, int b){
        return a+b;
    }

    public static void main(String[] args) {
        System.out.println(addition(10,20));
        System.out.println(addition(12, 13, 14));
        System.out.println(addition(12.4f, 10));
        System.out.println(addition(12, 10.9f));
    }
}
