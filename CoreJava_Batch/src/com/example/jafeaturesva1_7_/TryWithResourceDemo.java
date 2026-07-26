package com.example.jafeaturesva1_7_;

import java.io.*;

public class TryWithResourceDemo {
    public static void main(String[] args) throws IOException {
        try (FileOutputStream fis = new FileOutputStream(new File("text123.txt"))) {
            System.out.println("File Got Created" );
        }

    }
}
