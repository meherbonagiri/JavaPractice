package com.meher.overloading.calculator;

public class Calculator {

    public void add(int a, int b){

        int Addition = a+b;

        System.out.println(Addition);
    }

    public void add(int a, int b,  int c){

        int Addition = a + b + c;
        System.out.println(Addition);

    }

    public void add(double a, double b){

        double Addition = a + b;
        System.out.println(Addition);

    }


}

class Main{

    public static void main(String[] args) {

        Calculator c = new Calculator();

        c.add(2.1,3.1);
        c.add(1,2,3);
        c.add(5768,384);
    }
}
