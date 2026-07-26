package com.example.collectionsexample;

import java.util.HashMap;
import java.util.Map;

public class MapMethods {
    public static void main(String[] args) {
        Map map = new HashMap();
        map.put("name", "John");
        map.put("age", 30);
        map.put("city", "New York");
        System.out.println(map);

        //get method
        System.out.println(map.get("name"));

        //remove method
        map.remove("age");
        System.out.println(map);

        //containsKey method
        System.out.println(map.containsKey("city"));

        //containsValue method
        System.out.println(map.containsValue("New York"));

        //size method
        System.out.println(map.size());

        //isempty method
        System.out.println(!map.isEmpty());

        //clear method
        map.clear();
        System.out.println(map);

        //isEmpty method
        System.out.println(map.isEmpty());
    }
}
