package assignment_1;

public class FactorialNumber {
    public static void main(String[] args) {
        int num = 5;
        int fact = 1;
        for(int i = 1; i<=num;i++ ){
        fact = fact * i;
        }
        System.out.println("Factorial of " + num + " is " + fact);
    }
}



/*
public static int factorial(int num){
    if(num == 0 )
        return 1;
    else
        return num * factorial(num-1);
}

public static void main(String[] args) {
    int num = 5;
    int fact = factorial(num);
    System.out.println(fact);
}

*/