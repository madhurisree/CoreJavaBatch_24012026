package com.example.java8features;

public class Employee {
    public static void main(String[] args) {
        Bonus b = (salary) -> salary+(salary*2);

        System.out.println(b.caluculateSalary(1200));
    }
}
