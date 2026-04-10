package day7;

import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DemoIntegerStream {
    public static void main(String[] args) {
        List<Integer> lst = List.of(10,50,45,32,56,21,11,50,10,12,4,19,17,4,21,18,13,111);
        System.out.println("Initial list : " + lst);

        Stream<Integer> stream = lst.stream();
        List<Integer> mapped = stream.distinct().sorted().map((n) -> n*10).collect(Collectors.toList());
        System.out.println("List Element * 10 : " + mapped);

        stream = lst.stream();
        List<Integer> filtered = stream.filter((n)-> n%5==0).collect(Collectors.toList());
        System.out.println("List Elements divisible by 5 : " + filtered);

        stream = lst.stream();
        boolean result = stream.anyMatch((n)->n>100);
        System.out.println("Any elements greater then 100? : " + result);

        stream = lst.stream();
        result = stream.allMatch((n) -> n > 10);
        System.out.println("All elements greater then 10? : " + result);

        stream = lst.stream();
        Optional<Integer> first = stream.findFirst();
        first.ifPresent(System.out::println); //option 1
        first.ifPresentOrElse((n) -> System.out.println(n),()-> System.out.println("No data"));//option 2

        //option 3
        if(first.isPresent())
            System.out.println(first.get());
        else
            System.out.println("No data");

        //min
        stream = lst.stream();
        Optional<Integer> min = stream.min(Integer::compareTo);
        min.ifPresentOrElse((n) -> System.out.println(n),()-> System.out.println("No data"));

        //max
        stream = lst.stream();
        Optional<Integer> max = stream.max(Integer::compareTo);
        max.ifPresentOrElse((n) -> System.out.println(n),()-> System.out.println("No data"));

        //average
        stream = lst.stream();
        OptionalDouble avg = stream.mapToDouble(Double::valueOf).average();
        avg.ifPresentOrElse((n) -> System.out.println(n),()-> System.out.println("No data"));

        List<List<Integer>> nested = List.of(List.of(1,2), List.of(2,3), List.of(3,4));
        System.out.println("Initial nested list : " + nested);

        Stream<List<Integer>> nStream = nested.stream();
        System.out.println(nStream.count()); //3

        nStream = nested.stream();
        System.out.println(nStream.distinct().count()); //3

        nStream = nested.stream();
        System.out.println(nStream.flatMap((l) -> l.stream()).count()); //6

        nStream = nested.stream();
        System.out.println(nStream.flatMap((l) -> l.stream()).distinct().count()); //4
    }
}
