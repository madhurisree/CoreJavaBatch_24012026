package com.example.objectclassmethods;

public class Employee {
    String name;
    int id;
    double salary;
    public Employee(int id, String name,double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    //write hashcode and equals methodq for employee class
    public int hashCode() {
        System.out.println("Hashcode for id: " + id);
        return id; //using id as hashcode
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            System.out.println("Same reference");
            return true; //same reference
        }
        if (obj == null || getClass() != obj.getClass()) {
            System.out.println("Null or different class");
            return false; //null or different class
        }
        Employee other = (Employee) obj;
        System.out.println("Comparing id: " + id + " and " + other.id);//typecast to Employee
        return id == other.id; //compare id for equality

    }

    @Override
    public String toString() {
        //return super.toString(); //com.example.objectclassmethods.Employee@65ab7765
        //return  "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
        return this.name +" "+this.id; //return name of employee


    }


}
