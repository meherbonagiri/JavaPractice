package com.meher.filehandling.filewriter;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFileExample {

    public static void main(String[] args) {
        File file = new File("student.txt");

        FileWriter fw = null;

        {
            try {
                fw = new FileWriter(file);

                fw.write("Student Name: Meher Bonagiri\n");
                fw.write("Course: Java\n");
                fw.write("Topic: FileWriter\n");
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    if (fw != null){

                        fw.close();
                    }

                } catch (IOException e) {

                    e.printStackTrace();
                }



            }

        }
    }

}
