package com.example.constructorex;

class Parent{
    String name;
    Parent(String name){
        this.name=name;
        System.out.println("Parent Constructor");
    }
}
public class ConstructorOverridingEx extends Parent {
    ConstructorOverridingEx(){
        super("Sreenu");
        //super();
        System.out.println("Child Constructor");
    }

    public static void main(String[] args) {
        ConstructorOverridingEx c = new ConstructorOverridingEx();
        System.out.println("Name: "+c.name);
    }
}
