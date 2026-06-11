package com.meher.filehandling.bufferedwriter.practice;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class EmployeeBufferedWriter {

    public static void main(String[] args) {

        BufferedWriter br = null;

        /*Employee Report
         ---------------------
         Employee Id: 101
         Employee Name: Meher

         Employee Id: 102
         Employee Name: Rishabh Pant*/
        try{
            br = new BufferedWriter(new FileWriter(new File("D:\\MeherJavaPractice\\Employee.txt"), true));

            br.write("Employee Report");
            br.newLine();
            br.write("____________________");
            br.newLine();
            br.write("Employee ID: 104");
            br.newLine();
            br.write("Employee Name: Eoin Morgan");
            br.newLine();
            br.write("Employee ID: 105");
            br.newLine();
            br.write("Employee Name: Arjun");
            br.newLine();

        } catch(IOException e) {

            e.printStackTrace();

        } finally {
            if(br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
