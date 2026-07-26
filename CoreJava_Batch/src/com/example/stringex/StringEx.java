package com.example.stringex;

public class StringEx {
    public static void main(String[] args) {
        String str="Sreenu";
        str=str.concat("Tulasi");
        System.out.println(str);

        String str1="java";
        String str2="python";
        String str3="java";
        String str4=new String("java").intern();
        System.out.println(str1 == str2); //false
        System.out.println(str1.hashCode());
        System.out.println(str2.hashCode());

        System.out.println(str1 == str3); //true
        System.out.println(str3.hashCode());
        System.out.println(str1 == str4); //false

        String myName="Sreenu";
               String myName2="Python";
                String myName3="Sreenu";
        System.out.println(myName.equals(myName3));

        System.identityHashCode(myName);//false
        System.out.println(System.identityHashCode(myName));
        System.out.println(System.identityHashCode(myName2));
        System.out.println(System.identityHashCode(myName3));

        String j="java";
        String k="java";
        String l=new String("java");
        System.out.println(j == k); //true
        System.out.println(j == l); //false
        System.out.println("\n***********************************************\n");
        System.out.println(j.hashCode());
        System.out.println(k.hashCode());
        System.out.println(l.hashCode());
        System.out.println("\n***********************************************\n");

        System.out.println(System.identityHashCode(j));
        System.out.println(System.identityHashCode(k));
        System.out.println(System.identityHashCode(l));



    }
}
