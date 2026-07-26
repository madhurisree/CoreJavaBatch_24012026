package com.example.encapsulation;

public class Employee {
    public String name;
    public double salary;

    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Sreenu";
        emp.salary = 50000.0;

        System.out.println("Employee Name: " + emp.name);
        System.out.println("Employee Salary: " + emp.salary);
    }
}
