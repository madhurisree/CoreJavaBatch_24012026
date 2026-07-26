package com.example.java8features;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaWithForeach {
    public static void main(String[] args) {
        //Before java 8
        List<Integer> list = new ArrayList<>();
        Collections.addAll(list,1,2,3,4,5,6,7,8,9,10);

        for(Integer i:list){
            System.out.println(i);
        }

        //After java 8
        list.forEach(l -> System.out.println("After Java 8 "+ l));
    }
}
