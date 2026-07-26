package com.example.collectionsexample;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class IterateMapExample {
    public static void main(String[] args) {
//        Map map = new HashMap();
//        map.put("name", "John");
//        map.put("age", 30);
//        map.put("city", "New York");
//
//        //for-each loop to iterate over the map
//        for (Object key : map.keySet()) {
//            System.out.println(key + ": " + map.get(key));
//        }
//        //foreach loop value
//        for (Object value : map.values()) {
//            System.out.println(value);
//        }
        Map map2 = new HashMap();
        map2.put(1, "one");
        map2.put(2, "two");
        map2.put(3, "three");

        Set<Map.Entry<Integer,String>> set = map2.entrySet();
        //using entrySet to iterate over the map
        for (Map.Entry<Integer,String> entry : set) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
