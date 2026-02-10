package com.example.customclassloader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CustomClassLoader extends ClassLoader{

    private final String classPath;
    public CustomClassLoader(String classPath){
        this.classPath=classPath;
    }

    @Override
    protected Class<?> findClass(String className) throws ClassNotFoundException {

        try{
            byte[] classbytes = loadClassBytes(className);
            return defineClass(className,classbytes,0,classbytes.length); //define class convert byte code into jvm class
        }catch (IOException exception){
            throw new ClassNotFoundException("Class not found",exception);
        }

    }

    private byte[] loadClassBytes(String className) throws IOException {
        String filepath = classPath + "/" + className.replace(".","/") + ".class";
        return Files.readAllBytes(Paths.get(filepath));
    }
}
