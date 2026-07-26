package com.example.filehandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderExa {
    public static void main(String[] args) throws IOException {
        try(FileReader fr = new FileReader("Student.txt");){
            int ch;
            while((ch = fr.read()) != -1){
                System.out.print((char)ch);
            }
        }catch(IOException e){
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
