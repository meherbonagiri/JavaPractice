package com.meher.filehandling.fileclass;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileOperationsExample {

    public static void main(String[] args) throws IOException {

        File f = new File("C:\\Users\\ommeh\\OneDrive\\Desktop\\Meher_FullStack_Resume.docx");

        System.out.println(f.isDirectory());
        System.out.println(f.isFile());
        System.out.println(f.exists());
        System.out.println(f.getName());
        System.out.println(f.getAbsoluteFile());
        System.out.println(f.canExecute());
        System.out.println(f.canWrite());

        File f1 = new File("D:\\MeherJavaPractice");

        f1.mkdir();

        System.out.println("***********************************************************");
        System.out.println(f1.isDirectory());
        System.out.println(f1.isFile());
        System.out.println(f1.exists());
        System.out.println(f1.getName());
        System.out.println(f1.getAbsoluteFile());
        System.out.println(f1.canExecute());
        System.out.println(f1.canWrite());


        File f3 = new File("D:\\MeherJavaPractice\\notes.txt");
        f3.createNewFile();

        System.out.println(f3.isDirectory());
        System.out.println(f3.isFile());
        System.out.println(f3.exists());
        System.out.println(f3.getName());
        System.out.println(f3.getAbsoluteFile());
        System.out.println(f3.canExecute());
        System.out.println(f3.canWrite());


        FileWriter fw = null;

        try{

            fw = new FileWriter("D:\\MeherJavaPractice\\Notes.txt");

            fw.write("Meher Bonagiri");

            fw.flush();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}
