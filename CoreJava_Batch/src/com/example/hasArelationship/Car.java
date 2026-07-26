package com.example.hasArelationship;

public class Car {
//    Engine engine =new Engine();
//    //I have to call engine class method in car class method
//
//    public Engine getEngine() {
//        engine.start();
//        engine.stop();
//        return engine;
//    }

    Engine engine;
    public Car(Engine engine){
        this.engine=engine;
    }
    //setter and getter method for engine class
    public Engine getEngine() {
        return engine;
    }
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    void drive(){
        System.out.println("Car is driving");
    }
}
