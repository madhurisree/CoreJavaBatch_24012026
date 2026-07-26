package com.example.finalkeywordex;

public final class A {
       // final int value=20; //final variable
    final int value;
    {
        value=20; //final variable can be initialized in instance block
    }
    final int value2;
    public A(){
        value2=20;
    }

    final static int value3 =20;
    static final int value4 =20;

    //how do we intialize static final variable if we dont initialize it at the time of declaration
    static final int value5;
    static {
        value5=20; //final variable can be initialized in static block
    }

        final void display(){ //final method

            System.out.println("This is a final method");
        }

    public static void main(String[] args) {
        A a=new A();
        a.display();
    }
}
