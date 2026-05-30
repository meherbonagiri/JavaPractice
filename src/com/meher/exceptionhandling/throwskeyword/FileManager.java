package com.meher.exceptionhandling.throwskeyword;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileManager {
    public void readFile() throws FileNotFoundException {
        FileReader f = new FileReader("abc.txt");


    }
}
