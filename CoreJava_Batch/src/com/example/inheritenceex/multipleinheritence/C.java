package com.example.inheritenceex.multipleinheritence;

public class C implements A,B{
    @Override
    public void methodA() {
        System.out.println("methodA of interface A");

    }

    @Override
    public void methodB() {
        System.out.println("methodB of interface B");

    }

    public static void main(String[] args) {
        C obj = new C();
        obj.methodA();
        obj.methodB();
    }



}
