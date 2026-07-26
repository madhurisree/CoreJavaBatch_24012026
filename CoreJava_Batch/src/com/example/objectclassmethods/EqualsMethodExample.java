package com.example.objectclassmethods;

public class EqualsMethodExample {
    public static void main(String[] args) {
        String s1 = new String("Hello"); // s1 and s2 are two different objects in memory
        String s2 = new String("Hello"); // s1 and s2 are two different objects in memory

        System.out.println(s1 == s2); // false, because s1 and s2 reference different objects
        System.out.println(s1.equals(s2)); // true, because the content of s1 and s2 is the same
        //but why hashcode becomes true for s1 and s2
        System.out.println(s1.hashCode() == s2.hashCode()); // true, because the hash code of s1 and s2 is the same, as they have the same content
            //how do we check the memory fo eference
            System.out.println(System.identityHashCode(s1) == System.identityHashCode(s2)); // false, because s1 and s2 reference different objects in memory

    }
}
