package day6;

import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DemoIntStream {
    public static void main(String[] args) {
        int [] arr = {10,50,45,32,56,21,11,50,10,12,4,19,17,4,21,18,13};
        IntStream stream = Arrays.stream(arr);
        long count = stream.distinct().count();
        System.out.println("Distinct count : "+count);

        stream = Arrays.stream(arr);
        System.out.println("Distinct limit : ");
        stream.distinct().limit(10).forEach((n) -> System.out.println(n));
        
        stream = Arrays.stream(arr);
        System.out.println("Distinct sorted limit : ");
        stream.distinct().sorted().limit(10).forEach(System.out :: println);

        stream = Arrays.stream(arr);
        Set<Integer> primes = stream.filter(DemoLambda::isprimeNumber).boxed().collect(Collectors.toCollection(TreeSet::new));
        System.out.println("Prime numbers : "+primes);

        stream = Arrays.stream(arr);
        Set<Integer> squares = stream.map((n) -> n*n).boxed().collect(Collectors.toCollection(TreeSet::new));
        System.out.println("Square of number : " + squares);

        stream = Arrays.stream(arr);
        System.out.println("Drop the numbers less then 20 : ");
        stream.sorted().dropWhile((n) -> n<20).forEach(System.out::println);

        stream = Arrays.stream(arr);
        long total = stream.reduce(0, (n1,n2) -> n1+n2);
        System.out.println("Total of all numbers : " + total);

        stream = Arrays.stream(arr);
        OptionalInt min =  stream.min();
        if(min.isPresent()){
            System.out.println("Minimum among number: " + min);
        }

        stream = Arrays.stream(arr);
        OptionalInt max =  stream.max();
        if(min.isPresent()){
            System.out.println("Maximum among numbers : " + max);
        }

        stream = Arrays.stream(arr);
        OptionalDouble avg =  stream.average();
        if(min.isPresent()){
            System.out.println("Average of number: " + avg);
        }
    }
}



