package day6;

import java.util.ArrayList;
import java.util.List;

public class MathsLambda {

    public static int findCube(int n){
        return n*n*n;
    }
    
    public static int findNearestEven(int n){
        return n%2 == 0 ? n : n-1;
    }

    public static List<Integer> operateOnNumbers(Maths m, List<Integer> lst){
        List<Integer> map = new ArrayList<Integer>();
        for(Integer item : lst){
            map.add(m.apply(item));
        }
        return map;
    }
    
    public static void main(String[] args) {
        Maths square = (n) -> n*n;
        int result = square.apply(5);
        System.out.println("Square of number : "+ result);

        Maths factorial = (n) ->{
            int fact =1 ;
            for(int i=1;i<=n;i++){
                fact *= i;
            }
            return fact;
        };

        result = factorial.apply(5);
        System.out.println("Factorial of number : "+ result);
        
        List<Integer> lst = List.of(-2,-1,0,1,2,3,4,5);
        System.out.println("Original list : " + lst);
        List<Integer> even = operateOnNumbers(MathsLambda::findNearestEven, lst);
        // List<Integer> even = operateOnNumbers((n) -> (n%2==0) ? n:n-1, lst);
        System.out.println("Nearest even : " + even);

        List<Integer> cubes = operateOnNumbers(MathsLambda::findCube,lst);
        System.out.println("Cubes of numbers : " + cubes);

    }
}
