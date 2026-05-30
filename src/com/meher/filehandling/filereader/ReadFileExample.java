package com.meher.filehandling.filereader;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileExample {

    public static void main(String[] args) {
        FileReader fr = null;
        try {
            fr = new FileReader("student.txt");

            int a = fr.read();

            while (a!=-1){

                System.out.print((char)a);
                a = fr.read();

            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                fr.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

