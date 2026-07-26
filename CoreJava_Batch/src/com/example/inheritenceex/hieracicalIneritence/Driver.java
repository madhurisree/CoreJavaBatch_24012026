package com.example.inheritenceex.hieracicalIneritence;

class Vehicle {
    void start(){
        System.out.println("Vehicle is starting");
    }
     void stop() {
         System.out.println("Vehicle is stopping");
     }
}
class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}
class Bike extends Vehicle {
    void ride() {
        System.out.println("Bike is riding");
    }
}
public class Driver {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.drive();
        car.stop();
        Bike bike = new Bike();
        bike.start();
        bike.ride();
        bike.stop();
    }
}
