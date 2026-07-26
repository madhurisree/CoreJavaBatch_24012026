package com.example.collectionsexample;

public class Test {
    public static void main(String[] args) {
        Employee emp1 = new Employee(1, "John");
        Employee emp2 = new Employee(2, "John");
        Employee emp3 = new Employee(3, "Doe");
        System.out.println(emp1==emp2);

        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
    }
}
