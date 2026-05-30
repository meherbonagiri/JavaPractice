package com.meher.exceptionhandling.finallyblock;

public class Atm {

    public void withdraw(int balance, int amount){

            try {
                if (amount <= balance) {
                    balance = balance - amount;

                    System.out.println("Withdrawn Amount is: " + amount);
                    System.out.println("Balance is: " + balance);

                } else {

                    throw new ArithmeticException();

                }
            } catch (ArithmeticException e) {
                System.out.println("Arithemetic Exception");
            }
            finally {
                System.out.println("Transaction is finished");
            }

        System.out.println("***************************************************************");
        System.out.println("                                                               ");

    }
}
