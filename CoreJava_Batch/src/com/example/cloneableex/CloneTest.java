package com.example.cloneableex;

public class CloneTest {

    public static void main(String[] args) throws CloneNotSupportedException {
        Employee emp1 = new Employee(1, "Sreeni");
        Employee emp2 = (Employee) emp1.clone(); //not visible
        System.out.println("Employee 1: " + emp1.id);
        emp1.name = "Sreeni2";
        System.out.println("Employee 1: " + emp1.name);
        System.out.println("Employee 2: " + emp2.id);
        System.out.println("Employee 2: " + emp2.name);

        System.out.println(emp1 == emp2);
        System.out.println(emp1.equals(emp2));
        System.out.println(emp1.hashCode() == emp2.hashCode());
        System.out.println(emp1.hashCode());
        System.out.println(emp2.hashCode());

    }
}
