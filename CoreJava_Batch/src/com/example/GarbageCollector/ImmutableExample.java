package com.example.GarbageCollector;

public final class ImmutableExample {

    private final int id;
    private final String name;
    public ImmutableExample(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        ImmutableExample immutableExample = new ImmutableExample(1, "Sreenu");

        System.out.println(immutableExample.getId());
        System.out.println(immutableExample.getName());
    }


}
