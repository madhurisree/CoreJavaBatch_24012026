package com.example.jafeaturesva1_7_;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CreateFile {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("text1234.txt");
        Files.createFile(path);
        System.out.println("file created Succesfully");
    }
}
