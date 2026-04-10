package day6;

import java.util.ArrayList;
import java.util.List;

public class DemoGenericLambda {
    public static <T> List<T> operateOnData(IFunction<T> func,List<T> lst){
        List<T> mapped = new ArrayList<T>();
        for(T item : lst){
            mapped.add(func.apply(item));
        }
        return mapped;
    }
    public static void main(String[] args) {
        List<String> slist = List.of("mango", "banana","watermelon","strawnberry" , "orange");
        List<String> upper = operateOnData((s) -> s.toUpperCase(), slist);
        System.out.println(upper);

        List<Integer> lst = List.of(2,3,5,7);
        List<Integer> squares = operateOnData((n) -> n*n, lst);
        System.out.println(squares);
    }
}
