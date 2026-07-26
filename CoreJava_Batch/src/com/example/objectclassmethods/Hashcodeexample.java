package com.example.objectclassmethods;

public class Hashcodeexample {
    public static void main(String[] args) {
        String s1 = "Sreenu"; //this one create one object inside literalpool
        String s2 = "Sreenu"; //this one will not create new object because it is already present in literal pool it will point to the same object
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
    }
}
