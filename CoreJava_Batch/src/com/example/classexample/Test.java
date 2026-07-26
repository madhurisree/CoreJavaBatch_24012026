package com.example.classexample;

class A{
  static {
      System.out.println("Welcome A");
  }
}
class B{
    static {
        System.out.println("Welcome B");
    }
}
class C {
    static {
        System.out.println("Welcome C");
    }
}
public class Test {
    public static void main(String[] args) {
        System.out.println("Calling public class");
        new A();
        new B();
        new C();

    }
}
