package com.example.constructorex;

public class ScopeOfConstructor {
//    public ScopeOfConstructor() {
//        System.out.println("Constructor called");
//    }
    private ScopeOfConstructor(int a) {
        System.out.println("Constructor with parameter called: " + a);
    }
    static ScopeOfConstructor createScopeOfConstructor(int a) {
        return new ScopeOfConstructor(a);
    }

//    protected ScopeOfConstructor(int a, int b) {
//        System.out.println("Constructor with two parameters called: " + a + ", " + b);
//    }
//    ScopeOfConstructor(int a, int b, int c) {
//        System.out.println("Constructor with three parameters called: " + a + ", " + b + ", " + c);
//    }
}
