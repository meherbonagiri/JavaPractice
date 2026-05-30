package com.meher.exceptionhandling.trycatch;

public class Main {
    public static void main(String[] args) {

        DivisionCalculator d = new DivisionCalculator();

        d.divide(8,2);
        d.divide(10,0);
    }
}
