package com.example.jafeaturesva1_7_;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class WriteFiledemo {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("Students.txt");
        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");

        Files.write(path,list);

        System.out.println("data Writteen");
    }
}
