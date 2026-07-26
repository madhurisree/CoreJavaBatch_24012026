package com.example.cloneableex;

public class Test {
    public static void main(String[] args) {
        Employee emp1 = new Employee(1, "Sreeni");
        emp1.id=20;
        Employee emp2 = emp1;
        System.out.println("emp1: " + emp1.id);
        System.out.println("emp1: " + emp1.name);

        System.out.println("emp2: " + emp1.id);
        System.out.println("emp2: " + emp1.name);

        System.out.println(emp1 == emp2);
        System.out.println(emp1.equals(emp2));
        System.out.println(emp1.hashCode() == emp2.hashCode());
        System.out.println(emp1.hashCode());
        System.out.println(emp2.hashCode());

    }
}
