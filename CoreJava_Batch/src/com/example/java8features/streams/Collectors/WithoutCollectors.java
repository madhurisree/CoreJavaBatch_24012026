package com.example.java8features.streams.Collectors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class WithoutCollectors {

    public static void main(String[] args) {
        //List<String> result = new ArrayList<>();
        List<String> result = new CopyOnWriteArrayList<>();
        result.add("Hello");

        for(String s : result) {
           // System.out.println(s);
            if(s.startsWith("Hello")){
                result.add("Sreeni");
            }

        }
        System.out.println(result);
    }
}
