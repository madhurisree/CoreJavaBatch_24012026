package com.example.filehandling;

import java.io.*;

public class BufferReaderEx {
    public static void main(String[] args) throws IOException {
        File file = null;
        BufferedReader fr= null;
        try {
            file = new File("C://text/Student.txt");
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
