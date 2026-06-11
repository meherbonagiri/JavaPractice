package com.meher.filehandling.bufferedreader;

import java.io.*;

public class BufferedReaderExample {

    public static void main(String[] args) throws IOException {
        File file = new File("D:\\MeherJavaPractice\\notes.txt");
        FileReader fr;
        BufferedReader br;


        fr = new FileReader(file);
        br = new BufferedReader(fr);
        String data = null;

        try {

            data = br.readLine();

            while (data != null) {
                System.out.println(data);

                data = br.readLine();

            }
        }catch(IOException e){

            e.printStackTrace();

        }finally{

            if(data != null){
                br.close();
            }
        }
    }
}