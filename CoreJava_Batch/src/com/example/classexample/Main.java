package com.example.classexample;

public class Main {
    public static void main(String[] args) {
        Person person = new Person(); //this is called as an object creation
        System.out.println(person.hands =2);
        person.hands =2;
        int result = person.hands;
        System.out.println(result);

        person.speak();

        Person.walk();
        int id = Person.id;
        System.out.println(id);
    }
}
