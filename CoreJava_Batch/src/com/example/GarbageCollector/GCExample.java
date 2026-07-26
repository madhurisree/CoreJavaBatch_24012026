package com.example.GarbageCollector;

class Student{
    String name;
    Student(String name){
        this.name = name;
    }
}
public class GCExample {

    public static void main(String[] args) {

        String s="java";
       s= s.concat(" pogramming");
        System.out.println(s);
        Student s1 = new Student("Sreeni");

        s1=null;
        Student s2 = new Student("Sreeni");
        s2=null;

        System.gc();
        System.out.println("End");

        Student s3 = new Student("Sreeni");
        Student s4 = new Student("Sreeni");
        s3=s4;
        System.gc();
        System.out.println("End");

        new Student("Sreeni");
        System.gc();
        System.out.println("End");




    }


}
