package com.example.collectionsexample;

public class EmployeeTest {
    public int id;
   public  String name;
    EmployeeTest(int id, String name){
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "EmployeeTest{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
