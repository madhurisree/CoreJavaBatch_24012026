package com.example.abstractex.paymentex;

 abstract class Vechicle {
    abstract void start();
    abstract void stop();
}
public class Main{
    public static void main(String[] args) {
        Vechicle vechicle = new Vechicle() {
            @Override
            void start() {
                System.out.println("Vechicle is starting");
            }

            @Override
            void stop() {
                System.out.println("Vechicle is stopping");
            }
        };
        vechicle.start();
        vechicle.stop();
    }
}
