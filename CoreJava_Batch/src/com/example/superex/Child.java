package com.example.superex;

public class Child extends Parent {
    String name ="child";

    void display(){
        System.out.println("child class display method");
    }
        void show(){
            System.out.println("child class show method "+this.name);
            System.out.println("super class show method "+super.name);
             display();
             super.display();
        }
    public  Parent nontest(String name){
        this.name = name;
        return this;

    }




}
