package day6;

import java.util.ArrayList;
import java.util.List;

public class DemoLambda {

    public static boolean operateOnNumber(IPredicate p,int n){
        return p.test(n);
    }

    public static boolean isprimeNumber(int n){
        for(int i=2;i<n;i++){
            if (n%i==0) {
                return false;
            }
        }
        return true;
    }

    public static List<Integer> operateOnNumber(IPredicate p,List<Integer> lst){
        List<Integer> filtered = new ArrayList<Integer>();
        for(Integer item:lst){
            if(p.test(item)){
                filtered.add(item);
            }
        }
        return filtered;
    }

    public static void main(String[] args) {
        IPredicate iseven = (n) -> n%2==0;
        boolean result = iseven.test(10);
        System.out.println("Is Even : "+result);

        IPredicate isprime = (n) -> {
            for(int i=2;i<n;i++){
                if (n%i==0) {
                    return false;
                }
            }
            return true;
        };

        result = isprime.test(5);
        System.out.println("Is prime : "+result);

        // using static method operateOnNumber
        result = operateOnNumber((n) -> n>10, 12);
        System.out.println("Is Number greater than 10? : "+result);

        result = operateOnNumber((n) -> {
            for(int i=2;i<n;i++){
                if (n%i==0) {
                    return false;
                }
            }
            return true;
        }, 12);
        System.out.println("Is prime : "+result);

        // using static method isprimeNumber
        result = operateOnNumber(DemoLambda:: isprimeNumber, 12);
        System.out.println("Is Prime method : "+result);

        //using static List<Integer> operateOnNumber
        List<Integer> lst = List.of(2,3,5,7,12,45,78,56);

        List<Integer> filtered = operateOnNumber((n) -> n%2 ==0, lst);
        System.out.println("Even numbers from list : "+filtered);

        filtered = operateOnNumber(DemoLambda::isprimeNumber, lst);
        System.out.println("Prime Number form list : "+filtered);

    }   
}
