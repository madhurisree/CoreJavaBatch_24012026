package com.example.GarbageCollector;

public class Lazyintializationexample {

    private static Lazyintializationexample instance;

    private Lazyintializationexample() {
    }
    public static synchronized Lazyintializationexample getInstance() {
        if(instance == null) {
            instance = new Lazyintializationexample();
        }
        return instance;
    }
}
