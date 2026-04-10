package day5;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class DemoSet {
    public static void main(String[] args) {
        Set<String> set = new HashSet<String>();
        set.add("one");
        set.add("two");
        set.add("three");
        set.add("four");

        System.out.println(set);

        set.remove("four");
        System.out.println(set);

        System.out.println(set.contains("one"));

        System.out.println("Using for each method----------------");
        for(String item : set){
            System.out.println(item);
        }

        System.out.println("Using Iterator interface----------------");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

    }
}
