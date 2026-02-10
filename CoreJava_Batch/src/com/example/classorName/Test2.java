package com.example.classorName;

public class Test2 {
    public static void main(String[] args) throws ClassNotFoundException {
        System.out.println("Befor class.forname");
        Class.forName("Test1",true,Test1.class.getClassLoader());
        System.out.println("After class.forname");
        //System.out.println(Test1.staticVariable);
    }
}
