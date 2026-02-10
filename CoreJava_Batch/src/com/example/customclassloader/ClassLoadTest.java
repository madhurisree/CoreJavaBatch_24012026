package com.example.customclassloader;

class A{
    static {
        System.out.println("Class Name "+A.class.getName());
    }
}
class B{
    static {
        System.out.println("Class Name "+B.class.getName());
    }
}
public class ClassLoadTest {
    static {
        System.out.println("Class loaded only once");
    }
    {
        System.out.println("It is a non static block");
    }

    public static void main(String[] args) {
         A a;

    }
}
