package day5;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class DemoMap {
    public static void main(String[] args) {
        Map<Integer,String> map = new HashMap<Integer,String>();

        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");
        map.put(4, "four");

        System.out.println(map);

        map.remove(4);
        System.out.println(map);
        System.out.println(map.get(1));

        System.out.println(map.containsKey(1));
        System.out.println(map.containsValue("one"));

        System.out.println("Using key set and get(key) method----------");
        Set<Integer> keys = map.keySet();
        // keySet() returns a Set containing all the keys in the map
        for(Integer key: keys){
            System.out.println(key + ":" + map.get(key));
        }

        System.out.println("Using entryset method---------------------");
        Set<Entry<Integer,String>> entries = map.entrySet();
        // Entry is a object that holds both the Key and the Value together.
        for(Entry<Integer,String> entry: entries ){
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}
