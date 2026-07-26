package com.example.hasArelationship;

public class Main {
    public static void main(String[] args) {
        Engine engine = new Engine();

        Car car = new Car(engine);
        car.engine.start();
        car.engine.stop();
        car.drive();
        car.setEngine(engine);
        car.getEngine().start();
        car.getEngine().stop();


    }
}
