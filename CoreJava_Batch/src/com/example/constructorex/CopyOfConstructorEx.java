package com.example.constructorex;

public class CopyOfConstructorEx {
    String name;
    CopyOfConstructorEx(String name) {
        this.name = name;
    }
    //copyof constructor
    CopyOfConstructorEx(CopyOfConstructorEx obj) {
        this.name = obj.name;
    }
    public static void main(String[] args) {
        CopyOfConstructorEx obj1 = new CopyOfConstructorEx("John");
        CopyOfConstructorEx obj2 = new CopyOfConstructorEx(obj1);
        System.out.println("Name of obj1: " + obj1.name);
        System.out.println("Name of obj2: " + obj2.name);
    }
}
