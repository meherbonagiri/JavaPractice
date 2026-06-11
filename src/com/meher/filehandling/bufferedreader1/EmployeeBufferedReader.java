package com.meher.filehandling.bufferedreader1;

import java.io.*;

public class EmployeeBufferedReader {

    public static void main(String[] args) throws IOException {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(new File("D:\\MeherJavaPractice\\Employee.txt")));

            String Data = br.readLine();
            while (Data != null){
                System.out.println(Data);
                Data = br.readLine();
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }finally {
            if(br != null) br.close();
        }

        System.out.println("Read Line is Executing from Buffered Reader");
    }

}
