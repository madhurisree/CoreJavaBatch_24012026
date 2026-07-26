package com.project.studentmanagementsystem;

public class Student {
    static String name = "JNTUA UNIVERSITY";
    static{
        System.out.println("UNIVERSITY NAME :" + name);
    }
    //student information
    String collegeName;
    int studentId;
    String studentName;
    double marks;
    String groupName;

    void setData(String collegeName,int id, String name, double marks, String groupName){
        this.collegeName =collegeName;
        this.studentId = id;
        this.studentName = name;
        this.marks = marks;
        this.groupName = groupName;
    }
    void display(){
        System.out.println("COLLEGE NAME : " + collegeName);
        System.out.println("STUDENT ROLL NUMBER : " + studentId);
        System.out.println("STUDENT NAME : " + studentName);
        System.out.println("STUDENT MARKS : " + marks);
        System.out.println("GROUP NAME : " + groupName);
    }
}
