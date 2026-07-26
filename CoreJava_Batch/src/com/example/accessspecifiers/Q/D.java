package com.example.accessspecifiers.Q;

import com.example.accessspecifiers.P.A;

public class D extends A{
    public static void main(String[] args) {
        A a1 = new A();
//        System.out.println(a1.i);
//        System.out.println(a1.j);
//        System.out.println(a1.k);
        System.out.println(a1.l);
        D d = new D();
//        System.out.println(d.i);
//        System.out.println(d.j);
        System.out.println(d.k);
        System.out.println(d.l);
        d.display();

    }
}
