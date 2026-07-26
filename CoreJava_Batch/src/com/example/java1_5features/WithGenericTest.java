package com.example.java1_5features;

import java.util.ArrayList;
import java.util.List;

public class WithGenericTest {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Hello");
        list.add("World");
        //list.add(100);
        System.out.println(list.get(0));
        System.out.println(list.get(0));
    }
}
