package com.example.serializationex.staticex;

import java.io.Serializable;

public class Student implements Serializable {
    int id;
    String name;
    double fee;
    static String schoolName;
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public static void setSchoolName(String schoolName) {
            Student.schoolName = schoolName;
    }
    public static String getSchoolName() {
        return schoolName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", schoolName='" + schoolName + '\'' +
                '}';
    }
}
