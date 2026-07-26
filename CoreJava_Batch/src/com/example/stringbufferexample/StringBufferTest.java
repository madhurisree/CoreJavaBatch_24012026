package com.example.stringbufferexample;

public class StringBufferTest {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("hello");
        //Object obj = new Object();

        //System.out.println(obj);
        sb.append("programminjhkhjhjhjhj");
        System.out.println(sb);

        //(oldacapacity *2)+2=34
        //how to find capacity of string buffer
        System.out.println(sb.capacity());
        //but String buffer default capacity is 16 riht so how it is 34
        //when we create string buffer with string then capacity is (oldacapacity *2
        //)+2=34
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        //insert method
        sb.insert(5," java");
        System.out.println(sb);
        //replace
        sb.replace(0,5,"hi");
        System.out.println(sb);
        //delete
        sb.delete(0,3);
        System.out.println(sb);
        //reverse
        sb.reverse();
        System.out.println(sb);

        //length and capacity
        StringBuffer sb1 = new StringBuffer();
        System.out.println(sb1.capacity());
        sb1.append("hello");
        System.out.println(sb1.capacity());
        //charAt
        System.out.println(sb1.charAt(0));
        //setCharAt
        sb1.setCharAt(0,'H');
        System.out.println(sb1);

        //toString
        StringBuffer sb2 = new StringBuffer("hello");
        sb2.append("hello");
        StringBuffer sb3 = new StringBuffer("hello");
        //String str = sb1.toString();
        System.out.println(sb2);
        System.out.println(sb2.hashCode());
        System.out.println(sb3.hashCode());
        System.out.println(sb2.equals(sb3)); //if overiden equals method then it will return true otherwise false
        //overide equals method in string buffer class then it will return true otherwise false
        System.out.println(sb2 == sb3); //it will return false because sb2 and sb3 are different objects in memory





    }
}
