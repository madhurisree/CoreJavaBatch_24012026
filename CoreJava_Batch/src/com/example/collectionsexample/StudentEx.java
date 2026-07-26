package com.example.collectionsexample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StudentEx implements Comparator<StudentEx> {
    int id;
    String name;
    double fee;

    public StudentEx(int id, String name, double fee) {
        this.id = id;
        this.name = name;
        this.fee = fee;
    }

     @Override
    public String toString() {
         return "StudentEx{" +
                 "id=" + id +
                 ", name='" + name + '\'' +
                 ", fee=" + fee +
                 '}';
     }


    public static void main(String[] args) {
        StudentEx s1 = new StudentEx(1, "Alice", 1000.0);
        StudentEx s2 = new StudentEx(2, "Bob", 1500.0);
        StudentEx s3 = new StudentEx(3, "Charlie", 1200.0);

        List<StudentEx> list = Arrays.asList(s1, s2, s3);
        System.out.println("Before sorting:");
        System.out.println(list);
        list.sort(s1); // Sort using the compare method defined in StudentEx
        System.out.println("After sorting by fee:");
        System.out.println(list);
    }

    @Override
    public int compare(StudentEx o1, StudentEx o2) {
        //return Double.compare(o1.fee, o2.fee); // Sort by fee in ascending order
       // return o2.name.compareTo(o1.name); // Sort by name in descending order
        return Integer.compare(o1.id, o2.id); // Sort by id in ascending order

    }




}
