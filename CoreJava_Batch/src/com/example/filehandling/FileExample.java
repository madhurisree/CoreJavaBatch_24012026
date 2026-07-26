package com.example.filehandling;

import java.io.File;
import java.io.IOException;

public class FileExample {
    public static void main(String[] args) {
        File file = new File("Student.txt");
        try {
            //create a file
            if(file.createNewFile()){
                System.out.println("File created: " + file.getName());
            }else{
                System.out.println("File already exists.");
            }

            //file info
            System.out.println("Absolute Path: "+ file.getAbsolutePath());
            System.out.println("Writable: "+ file.canWrite());
            System.out.println("Readable: "+ file.canRead());
            System.out.println("File Size in bytes: "+ file.length());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
