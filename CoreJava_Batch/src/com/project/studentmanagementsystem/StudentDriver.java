package com.project.studentmanagementsystem;

public class StudentDriver {
    public static void main(String[] args) {
        System.out.println("EXECUTED FROM MAIN METHOD");
        Student student1 = new Student();
        student1.setData("SREE RAMA ENGINEERING COLLEGE",101,"Venu",95,"CSC");
        student1.display();
        System.out.println("--------------------------------------------------------------");
        Student student2 = new Student();
        student2.setData("VARSHINI LERANING PLATFORM COLLEGE",102,"Supriya",90,"MBA");
        student2.display();
        System.out.println("--------------------------------------------------------------");
        Student student3 = new Student();
        student3.setData("ANNAMACHARYA ENGINEERING COLLEGE",103,"Neeraja",85, "MECHANICAL");
        student3.display();
    }
}
