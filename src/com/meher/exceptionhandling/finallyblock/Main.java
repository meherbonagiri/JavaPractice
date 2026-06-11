package com.meher.exceptionhandling.finallyblock;

public class Main {

    public static void main(String[] args) {

        Atm a = new Atm();

        a.withdraw(2000, 500);
        a.withdraw(500, 2000);
    }
}
