package com.example.java8features;

public class TestEx {
    public static int add(int a,int b){
        return a+b;
    }

    public static void main(String[] args) {
        Calculator cal =(a,b) -> add(a,b);

        System.out.println(cal.operation(10,20));

        Calculator cal2 = TestEx::add;
        System.out.println(cal2.operation(30,20));

    }
}
