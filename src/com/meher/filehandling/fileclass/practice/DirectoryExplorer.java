package com.meher.filehandling.fileclass.practice;

import java.io.File;

public class DirectoryExplorer {

    public static void main(String[] args) {

        File directory = new File("D:\\MeherJavaPractice");
        System.out.println(directory.exists());
        System.out.println(directory.isDirectory());
        if(directory.exists() && directory.isDirectory()){

            File[] files = directory.listFiles();

            if(files != null){

                for(File file:files){

                    System.out.println(file.getName());

                }
            }
        }

    }
}