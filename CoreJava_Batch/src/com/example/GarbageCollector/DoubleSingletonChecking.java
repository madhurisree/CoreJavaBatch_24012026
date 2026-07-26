package com.example.GarbageCollector;

public class DoubleSingletonChecking {
    private static volatile DoubleSingletonChecking instance;

    private DoubleSingletonChecking() {

    }
    private static DoubleSingletonChecking getInstance() {
        if (instance == null) {
            synchronized (DoubleSingletonChecking.class) {
                if(instance == null) {
                    instance = new DoubleSingletonChecking();
                }
            }
        }
        return instance;
    }
}
