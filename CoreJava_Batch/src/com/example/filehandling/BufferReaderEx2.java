package com.example.filehandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class BufferReaderEx2 {
    public static void main(String[] args) throws IOException {
        File file = null;
        BufferedReader fr= null;
        try {
            file = new File("Output.txt");
           fr = new BufferedReader(new FileReader(file));
            String line;
            while ((line = fr.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            System.out.println("This block will always execute, regardless of exceptions.");
            file.delete();
            fr.close();

        }
    }
}
