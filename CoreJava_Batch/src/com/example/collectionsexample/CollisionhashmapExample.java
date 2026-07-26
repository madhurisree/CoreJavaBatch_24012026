package com.example.collectionsexample;

public class CollisionhashmapExample {
    public static void main(String[] args) {

        //collison in hashmap
        // In a HashMap, a collision occurs when two different keys produce the same hash code.
        // When this happens, the HashMap uses a linked list or a balanced tree to store the entries that have the same hash code. This can lead to performance degradation if there are many collisions

        //Treefication in HashMap
        // Treeification is a process in which a linked list of entries in a HashMap is converted into a balanced tree (like a Red-Black Tree) when the number of entries in the linked list exceeds a certain threshold (usually 8). This helps to improve the performance of the HashMap by reducing the time complexity of lookups from O(n) to O(log n) in cases of collisions.
        EmployeeTest emp1 = new EmployeeTest(1, "John");
        EmployeeTest emp2 = new EmployeeTest(2, "Jane");
        EmployeeTest emp3 = new EmployeeTest(3, "Doe");

        System.out.println(emp1.hashCode());
        System.out.println(emp2.hashCode());
        System.out.println(emp3.hashCode());
    }
}
