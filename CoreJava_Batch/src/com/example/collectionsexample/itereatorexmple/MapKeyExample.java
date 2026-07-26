package com.example.collectionsexample.itereatorexmple;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapKeyExample {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Cherry");
        map.put(102, "Mango");
        map.put(103, "Banana");

        Iterator<Integer> iterator = map.keySet().iterator();
        //i wnt to retur value of the key 101
        while(iterator.hasNext()) {
            Integer key = iterator.next();
            System.out.println(key + ": " + map.get(key));

        }

        Iterator<String> iterator1 = map.values().iterator();
        //i wnt to retur value of the key 101
        while(iterator1.hasNext()) {
            String key = iterator1.next();
            System.out.println(key + ": " + map.get(key));

        }

        Set<Map.Entry<Integer,String>> set = map.entrySet();
        //using entrySet to iterate over the map
        for (Map.Entry<Integer,String> entry : set) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        Iterator<Map.Entry<Integer,String>> iterator2 = map.entrySet().iterator();

        while(iterator2.hasNext()) {
            Map.Entry<Integer,String> entry = iterator2.next();
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

    }
}
