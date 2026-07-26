package com.example.accessspecifiers.Q;

import com.example.accessspecifiers.P.A;

public class C {

    public static void main(String[] args) {
        A a1 = new A();
//        System.out.println(a1.i); //not visiable
//        System.out.println(a1.j); //not visible
//        System.out.println(a1.k); //not visible
        System.out.println(a1.l); //visible
    }
}
