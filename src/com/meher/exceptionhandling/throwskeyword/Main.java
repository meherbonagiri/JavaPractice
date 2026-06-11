package com.meher.exceptionhandling.throwskeyword;

import java.io.FileNotFoundException;

public class Main {

    public static void main(String[] args){

        FileManager f = new FileManager();

        try {
            f.readFile();
        } catch (FileNotFoundException e) {
            System.out.println("File Not Found Exception");
        }


    }
}
