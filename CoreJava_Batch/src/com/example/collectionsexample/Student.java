package com.example.collectionsexample;

import java.util.HashSet;
import java.util.Set;

public class Student {

    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    //hashCode and equals are not overridden, so the default implementation from Object class will be used, which compares memory addresses
    public int hashCode() {
        return id; // This is a simple hash code implementation based on the id field
    }

    public boolean equals(Object other) {
        if (this == other) return true; // Check if they are the same object in memory
        if (other == null || getClass() != other.getClass()) return false; // Check if the other object is null or of a different class
        Student student = (Student) other; // Cast the other object to Student
        return id == student.id && name.equals(student.name); // Compare the id and name fields for equality
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    public static void main(String[] args) {
        Student s1 = new Student(1, "Alice");
        Student s2 = new Student(2, "Bob");
        Student s3 = new Student(3, "Charlie");
        Student s4 = new Student(1, "Alice");
        System.out.println(s1 == s4); // false, because they are different objects in memory
        System.out.println(s1.hashCode());
        System.out.println(s4.hashCode());
        System.out.println(s1.equals(s4)); // false, because equals is not overridden to compare content


        Set students = new HashSet<>();
        System.out.println(students.add(s1)); // true
        System.out.println(students.add(s2)); // true
        System.out.println(students.add(s3)); // true
        System.out.println(students.add(s4)); // true, because s1 and s4 are different objects in memory and equals is not overridden
        System.out.println(students);


        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}
