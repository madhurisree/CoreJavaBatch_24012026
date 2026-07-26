package com.example.GarbageCollector;

public class TestSingleton {
    public static void main(String[] args) {
        Singleton s1 = Singleton.getInstance();
        System.out.println(s1.hashCode());

        Singleton s2 = Singleton.getInstance();
        System.out.println(s2.hashCode());

        System.out.println(s1 == s2);

        Lazyintializationexample lazyintializationexample = Lazyintializationexample.getInstance();
        Lazyintializationexample lazyintializationexample2 = Lazyintializationexample.getInstance();
        System.out.println(lazyintializationexample.hashCode());
        System.out.println(lazyintializationexample2.hashCode());
        System.out.println(lazyintializationexample == lazyintializationexample2);

    }
}
