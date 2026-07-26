package com.example.java8features;

import java.util.function.Predicate;

public class DemoPredicate {

    public static void main(String[] args) {
        Predicate<Double> greater = x -> x > 50;
        System.out.println("Result  "+greater.test(60.0));

        Predicate<Integer> even = n -> n%2 ==0;
        System.out.println(even.test(60));
        System.out.println(even.test(11));

        Predicate<String> validUser = name -> name.length() <= 5;
        System.out.println(validUser.test("Sreen"));
    }
}
