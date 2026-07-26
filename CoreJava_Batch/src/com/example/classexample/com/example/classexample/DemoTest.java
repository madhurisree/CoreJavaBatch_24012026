package com.example.classexample.com.example.classexample;

public class DemoTest {

    static {
        System.out.println("welcome to static block");
    }
    static int b = print("B intialized");
    static int a = print("A intialized");
    static int print(String value){
        System.out.println("Print message "+value);
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Welcome To Main Method");
    }
}
