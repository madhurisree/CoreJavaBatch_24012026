package com.example.java8features;

import java.util.function.UnaryOperator;

public class UnaryOperatorex {
    public static void main(String[] args) {
        UnaryOperator<Integer> square = n->n*n;
        System.out.println(square.apply(5));


    }
}
