package com.example.jafeaturesva1_7_;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.stream.Stream;

public class ReadDataFromFile {

    public static void copyFile() throws IOException {
        Path source = Paths.get("Students.txt");
        Path target = Paths.get("backup.txt");

        Files.copy(source,target,
        StandardCopyOption.REPLACE_EXISTING);

        System.out.println("File Copied");
    }

    public static void moveFile() throws IOException {
        Path source = Paths.get("Students.txt");
        Path target = Paths.get("backup.txt");

        Files.move(source,target,
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("File Moved");
    }

    public static void deleteFile() throws IOException {
        Path target = Paths.get("backup.txt");

       Files.delete(target);

        System.out.println("File Got deleted");
    }

    public static void bigFileRead() throws IOException {
        Path source = Paths.get("Student.txt");
        List<String> lines = Files.lines(source).toList();
        for(String line: lines){
            System.out.println(line);
        }


    }



    public static void fileInfo() throws IOException {
        Path path = Paths.get("Student.txt");
        System.out.println("File Name : "+path.getFileName());

        System.out.println("Absolute Path : "+path.toAbsolutePath());

        System.out.println("Readable Path : "+Files.isReadable(path));

        System.out.println("writeable Path : "+Files.isWritable(path));

        System.out.println("File Size : "+Files.size(path));
    }


    public static void main(String[] args) throws IOException {
        Path path = Paths.get("Student12.txt");

        if(Files.exists(path)){
            System.out.println("File Exists");

            List<String> list = Files.readAllLines(path);

            for (String str : list) {
                System.out.println(str);
            }
        }
        else {
            System.out.println("File Not Exists");
        }
        //copyFile();
       // moveFile();
        //deleteFile();
        bigFileRead();
        fileInfo();

    }
}
