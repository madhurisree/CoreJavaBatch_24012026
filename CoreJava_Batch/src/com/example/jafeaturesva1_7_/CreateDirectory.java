package com.example.jafeaturesva1_7_;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CreateDirectory {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("Students");

        Files.createDirectories(path);

        System.out.println("Directory successfully created");

    }
}
