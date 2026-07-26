package com.example.cloneableex.deepcloningEx;

public class Student implements Cloneable {

    int id;
    String name;
    Address address;
    int[] marks;


    public Student(int id, String name, Address address, int marks) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.marks = new int[]{marks};
    }

    //deep cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        Student student = (Student) super.clone();
        student.address = (Address) address.clone();
        return student;
    }

        @Override
    public String toString() {
            return "Student{" +
                    "id=" + id +
                    ", name='" + name + '\'' +
                    ", address=" + address +
                    ", marks=" + marks[0] +
                    '}';
        }
}
