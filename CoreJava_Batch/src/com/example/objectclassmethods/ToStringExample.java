package com.example.objectclassmethods;

public class ToStringExample {
    public static void main(String[] args) {
        Employee emp = new Employee(101, "Sreenu", 50000);
        Employee emp1 = new Employee(1, "John", 50000);
        Employee emp2 = new Employee(1, "John", 50000);
        Employee emp3 = new Employee(2, "Jane", 60000);
        System.out.println(emp); // Implicitly calls emp.toString()
            System.out.println(emp1); // Implicitly calls emp1.toString()
            System.out.println(emp2); // Implicitly calls emp2.toString()
            System.out.println(emp3); // Implicitly calls emp3.toString()
        System.out.println(emp1.equals(emp2));
        System.out.println(emp1.hashCode() == emp2.hashCode());
    }
}
