package com.example.java8features;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestCollections {

    public static void main(String[] args) {
        TestCollections testCollections = new TestCollections();
        List<Integer> list = new ArrayList<>();
        Collections.addAll(list,1,2,4,3,5,6,7,8,9,10);
        System.out.println("Without Sorting Technique : "+list);
        //sorting
        Collections.sort(list, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a-b;
            }
        });
        System.out.println("With Sorting technique "+list);

        //After Java 8
        Collections.sort(list, (a,b) -> a-b);
        System.out.println("After Java 8 sort method : "+list);






    }
}
