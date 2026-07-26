package com.example.cloneableex.deepcloningEx;

public class DeepTest {
    public static void main(String[] args) throws CloneNotSupportedException {

        Address address = new Address("123 Main St", "Cityville");
        Student emp1 = new Student(1, "Sreeni", address, 20);

        // Shallow cloning
        Student emp2 = (Student) emp1.clone();

        System.out.println("emp1: " + emp1);
        System.out.println("emp2: " + emp2);

        // Modifying the address of emp2 will affect emp1 due to shallow cloning
      emp2.address.city = "New York";
      emp2.name = "Venu";
        emp2.marks = new int[]{30};
        System.out.println("After modifying emp2's address:");
        System.out.println("emp1: " + emp1);
        System.out.println("emp2: " + emp2);

        Student[] employees = new Student[2];
        employees[0] = emp1;
        employees[1] = emp2;
            System.out.println("Employees array:");
        for (Student emp : employees) {
            System.out.println(emp);
        }
        Student[] clonedEmployees = employees.clone();
        System.out.println("Cloned Employees array:");
        for (Student emp : clonedEmployees) {
            System.out.println(emp);
        }
    }
}
