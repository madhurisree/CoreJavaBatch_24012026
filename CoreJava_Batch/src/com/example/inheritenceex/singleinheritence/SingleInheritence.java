package com.example.inheritenceex.singleinheritence;

class Employee {  //parent class Employee
    void work(){
        System.out.println("employee is working");
    }
}

class Developer extends Employee {//child class of parent class Employee
    void develop(){
        System.out.println("developer is developing");
    }
}

public class SingleInheritence { //main class
    public static void main(String[] args) {
        Developer dev = new Developer();
        dev.work(); // inherited method
        dev.develop(); // own method
    }
}
