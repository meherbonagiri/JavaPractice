package com.meher.filehandling.filereader;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileExample2 {

    public static void main(String[] args) throws IOException {

        File file = new File("D:\\FSJD\\01CJ\\1JB\\Example2.java");

        FileReader fr = null;
        try {
            fr = new FileReader(file);

            int a = fr.read();

            while(a != -1){

                System.out.print((char) a);


                a = fr.read();
            }

        } catch (FileNotFoundException e) {
            fr = new FileReader("student.txt");

            int a = fr.read();

            while(a != -1){
                System.out.print((char) a);
                a = fr.read();

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally {
            if(fr != null){
                fr.close();
    }
}}}
