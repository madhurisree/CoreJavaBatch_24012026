package com.example.serializationex;

import java.io.Serializable;

public class Address  {
    int sno;
    String sname;
    Address(int sno, String sname){
        this.sno = sno;
        this.sname = sname;
    }
     @Override
    public String toString() {
         return "Address{" +
                 "sno=" + sno +
                 ", sname='" + sname + '\'' +
                 '}';
     }
}
