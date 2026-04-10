package day5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DemoList {
    public static void main(String[] args) {
        List<Object> lst = new ArrayList<Object>();
        lst.add(10);
        lst.add("test");
        lst.add(12.5f);
        lst.add(true);
        lst.add(123);

        System.out.println(lst);
        // lst.remove(true); //remove method may not work for the values but for the indexes 
        lst.remove(4);
        System.out.println(lst);

        // get method expects the index and return value at that index 
        System.out.println(lst.get(1)); 

        //basic for loop
        // use size() methind to get the length of the list 
        System.out.println("Using Basic for loop --------------------");
        for (int i =0;i<lst.size();i++){
            System.out.println(lst.get(i));
        }

        //for each loop
        System.out.println("Using for each loop--------------------");
        for(Object o :lst){
            System.out.println(o);
        }

        //iterator loop
        System.out.println("Using Iterator Interface--------------------");
        Iterator<Object> it = lst.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());    
        }      

        System.out.println(lst.contains(10)); // return true or false 

        List<Integer> lst1 = List.of(1,2,3,4,5,6); // this is immutable collection
        System.out.println(lst1);
        // lst1.add(20);  //java.lang.UnsupportedOperationException

        // Integer i = (Integer) lst.get(1); //gives java.lang.ClassCastException:
    }
}
