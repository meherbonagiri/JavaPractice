package com.meher.filehandling.filewriter.practice;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class EmployeeWriter {

    public static void main(String[] args) throws IOException {

        File file = new File("D:\\MeherJavaPractice\\Employee.txt");
        FileWriter fw = null;

        try{
            fw = new FileWriter(file);
            fw.write("Employee Id: 101\n");
            fw.write("Employee Name: Meher\n");
            fw.write("Salary: 85000\n");
            fw.write("Location: New Jersey\n");

            fw.write(" \n");
            fw.write(" \n");

            fw.write("Employee Id: 102\n");
            fw.write("Employee Name: Rishabh Pant\n");
            fw.write("Salary: 85000\n");
            fw.write("Location: New Jersey\n");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }finally {
            if(fw != null){
                fw.close();
            }
        }
    }
}
