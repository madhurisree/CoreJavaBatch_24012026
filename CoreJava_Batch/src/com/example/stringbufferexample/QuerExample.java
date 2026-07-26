package com.example.stringbufferexample;

public class QuerExample {
    public static void main(String[] args) {
     StringBuffer query=new StringBuffer();
        query.append("select * from student where name='john' and city='new york'");
        query.append("order by name");
        query.append("limit 10");
        System.out.println(query.toString());

    }
}
