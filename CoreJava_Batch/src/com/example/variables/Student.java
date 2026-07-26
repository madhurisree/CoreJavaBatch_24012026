package com.example.variables;

public class Student {
    //static variable
    public static String collegeName="JNTUA University";
    public static String location;
    public static String groups;



    static{
        location = "Anathapuram";

    }
    public static void getGroups(){
        groups = "CSC,Mech,EEE";
        System.out.println(groups);

    }

    public static void main(String[] args){
        System.out.println("Main Method");
        System.out.println(Student.collegeName);
        System.out.println(Student.location);
        Student.getGroups();
    }
}
