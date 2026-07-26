package com.example.cloneableex.shallowcloningEx;

public class ShallowTest {
    public static void main(String[] args) throws CloneNotSupportedException {
        Address address = new Address("123 Main St", "Cityville");
        Student emp1 = new Student(1, "Sreeni", address);

        // Shallow cloning
        Student emp2 = (Student) emp1.clone();

        System.out.println("emp1: " + emp1);
        System.out.println("emp2: " + emp2);

        // Modifying the address of emp2 will affect emp1 due to shallow cloning
      emp2.address.city = "New York";
      emp2.name = "Venu";
        System.out.println("After modifying emp2's address:");
        System.out.println("emp1: " + emp1);
        System.out.println("emp2: " + emp2);
    }
}
