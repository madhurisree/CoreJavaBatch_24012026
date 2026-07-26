package com.example.cloneableex;

public class Employee implements Cloneable {
    int id;
    String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

//    @Override
//    public Employee clone() {
//        try {
//            Employee clone = (Employee) super.clone();
//            // TODO: copy mutable state here, so the clone can't change the internals of the original
//            return clone;
//        } catch (CloneNotSupportedException e) {
//            throw new AssertionError();
//        }
//    }


    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
