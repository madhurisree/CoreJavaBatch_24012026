package com.example.java8features;

interface Addition {
    int add(int a, int b) ;
}

public class TestAddition{
    public static void main(String[] args) {
        Addition addition = (a,b)->a+b;
        int add = addition.add(10, 20);
        System.out.println("Add "+add);

        Addition addition1 = (a,b)->{

            return (a+b);
        };
        System.out.println(addition1.add(10, 20));
    }
}
