package com.example.collectionsexample;

import java.util.HashSet;
import java.util.Set;

public class Emp {

    int id;
    String name;
    public Emp(int id, String name){
        this.id = id;
        this.name = name;
    }
    // if we do not override equals and hashcode method then it will compare the reference of the object and not the content of the object
    // so if we want to compare the content of the object then we need to override equals and hashcode method
    // if we do not override equals and hashcode method then it will compare the reference of the object and not the content of the object
    // so if we want to compare the content of the object then we need to override equals and hashcode method
    // if we do not override equals and hashcode method then it will compare the reference of the object and not the content of the object
    // so if we want to compare the content of the object then we need to override equals and hashcode method
    //hashcode method based on the content of the object
    public int hashCode(){
        return id;
    }
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        Emp emp = (Emp) o;
        return id == emp.id && name.equals(emp.name);
    }

     @Override
    public String toString() {
         return "Emp{" +
                 "id=" + id +
                 ", name='" + name + '\'' +
                 '}';
     }

    public static void main(String[] args) {
        Emp emp1 = new Emp(1, "John");
        Emp emp2 = new Emp(2, "John");
        Emp emp3 = new Emp(3, "Doe");
        System.out.println(emp1==emp2); //how it is false because emp1 and emp2 are different objects in memory
        Set s = new HashSet();
        System.out.println(s.add(emp1));
        System.out.println(s.add(emp2)); // it is true because emp1 and emp2 are different objects in memory
        System.out.println(s.add(emp3));
        //I have overridden the equals and hashcode method so it will compare the content of the object and not the reference of the object
        System.out.println(s.add(new Emp(1, "John"))); // it is false because emp1 and new Emp(1, "John") are same in content but different in reference
        System.out.println(s.add(new Emp(2, "Doe")));
        System.out.println(s.add(emp1)); // it is false because emp1 and emp1 are same in content and reference

        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
    }
}
