package com.example.innerclasses;

public class Test {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.displayMessage();

        //Static Inner class
        StaticOuter.InnerClass innerClass = new StaticOuter.InnerClass();
        innerClass.displayMessage();

        //local class inside method

        OuterEx obj = new OuterEx();
        obj.showMessage();


        //Annonymous inner class
        Animal animal = new Animal(){
            void sound(){
                System.out.println("I'm a Animal");
            }
        };
        animal.sound();

        Vehicle vehicle = new Vehicle() {
            @Override
            public void sound() {
                System.out.println("I'm a Vehicle");
            }
        };
        vehicle.sound();

        //java 8 lambda expression
        Vehicle vehicle2 = ()  -> System.out.println("I'm a Vehicle");
        vehicle2.sound();

        Vehicle vehicle3 = () -> System.out.println("I'm a Vehicle");
        vehicle3.sound();

    }
}
