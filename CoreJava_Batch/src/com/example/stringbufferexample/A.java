package com.example.stringbufferexample;

public class A {
   String name;
   int id;
   public A(String name, int id) {
       this.name = name;
       this.id = id;
   }
    @Override
    public String toString() {
        return name+" "+id;
    }

    public static void main(String[] args) {
        A a=new A("john",1);
        System.out.println(a);
    }
}
