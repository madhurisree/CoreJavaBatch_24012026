package com.example.java8features;

import java.util.function.BinaryOperator;

public class DemoBinaryOperator {
    public static void main(String[] args) {
        BinaryOperator<Integer> add =(a,b)->a+b;
        System.out.println(add.apply(5,5));
    }
}
