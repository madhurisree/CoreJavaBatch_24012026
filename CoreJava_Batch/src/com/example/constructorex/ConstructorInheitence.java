package com.example.constructorex;
class Object{
    Object(){
        System.out.println("Object class constructor");
    }
}
class A extends Object{
    A(){
        super();
        System.out.println("A class constructor");
    }
}
class B extends A{
    B(){
        System.out.println("B class constructor");
    }
}
class C extends B{
    C(){
        System.out.println("C class constructor");
    }
}
public class ConstructorInheitence {
    public static void main(String[] args) {
        C c=new C();

    }
}
