package day6;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DemoListStream {
    public static void main(String[] args) {
        List<String>  colors = List.of("Red", "orange", "Yellow", "green", "Blue", "indigo", "Violet");
        System.out.println("Initial list : " + colors);
        
        Stream<String> stream = colors.stream(); 
        List<String> upper = stream.map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("Uppercase list : "+upper);

        stream = colors.stream(); 
        List<String> lower = stream.map(String::toLowerCase).collect(Collectors.toList());
        System.out.println("Lowercase list : " + lower);

        stream = colors.stream(); 
        // List<String> lessThenM = stream.filter((c) -> c.compareToIgnoreCase("m") < 0).sorted().collect(Collectors.toList());
        List<String> lessThenM = stream.filter((c) -> c.compareTo("m") < 0).sorted(String.CASE_INSENSITIVE_ORDER).collect(Collectors.toList());
        System.out.println("Colors less then 'm' : " + lessThenM);

        stream = colors.stream(); 
        // List<String> lessThenMDesc = stream.filter((c) -> c.compareToIgnoreCase("m") < 0).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        List<String> lessThenMDesc = stream.filter((c) -> c.compareTo("m") < 0).sorted(String.CASE_INSENSITIVE_ORDER.reversed()).collect(Collectors.toList());
        System.out.println("Colors less then 'm' (Desc) : " + lessThenMDesc);

        stream = colors.stream();
        List<String> fiveLess = stream.filter((c) -> c.length()<=5).sorted().collect(Collectors.toList());
        System.out.println("Colors with of less then 5 alphabets : " + fiveLess);

        stream = colors.stream();
        List<String> fiveLessDesc = stream.filter((c) -> c.length()<=5).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println("Colors with of less then 5 alphabets (Desc): " + fiveLessDesc);

    }
}
