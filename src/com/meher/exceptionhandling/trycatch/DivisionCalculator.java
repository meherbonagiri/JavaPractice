package com.meher.exceptionhandling.trycatch;

public class DivisionCalculator {

    public void divide (int a, int b){

        try{
        int c = a/b;
        System.out.println("The result of the division is: "+c);

    }catch(ArithmeticException e){
            System.out.println("Arithemetic Exception");

        }

        System.out.println("End of Program");
    }
}
