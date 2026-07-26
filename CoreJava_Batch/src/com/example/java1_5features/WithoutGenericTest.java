package com.example.java1_5features;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("ALL")
public class WithoutGenericTest {
    public static void main(String[] args) {
        List list = new ArrayList();
        list.add("java");
        list.add(100);

        String name = (String)list.get(0);
        System.out.println("Name "+name);
        Integer object = (Integer) list.get(1);
        System.out.println("Number "+object);

        String name2 = (String) list.get(1);
        System.out.println(name2);
    }
}
