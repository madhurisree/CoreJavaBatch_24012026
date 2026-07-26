package com.example.java8features;

public class TestSquare {
    public static void main(String[] args) {
        Square s =(x) ->x*x;
        System.out.println(s.findSquare(6));
    }
}
