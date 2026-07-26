package com.example.objectcreation;

class Animal{
    int a; //declaration
   // int a =10; //intialization

}
class Dog extends Animal {

}
public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();

        Animal a = new Dog(); //instantiation

        System.out.println(d instanceof Dog);
        System.out.println(d instanceof Animal);

        Student s1 = new Student();
        //student s1; //declaration
        //s1 assigne to student object //intialization
        //instatiation //object creation



    }
}
