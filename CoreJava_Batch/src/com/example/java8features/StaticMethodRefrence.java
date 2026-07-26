package com.example.java8features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StaticMethodRefrence {

    public static int compare(Integer a, Integer b){
        return a.compareTo(b);

    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,4,3,5,6,7,8,9,10);

        //numbers.sort((a,b) -> compare(a,b));
        numbers.sort(StaticMethodRefrence::compare);

        System.out.println(numbers);
    }
}
