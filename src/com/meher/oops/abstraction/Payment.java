package com.meher.oops.abstraction;

public abstract class Payment {

    public void paymentStatus(){

        System.out.println("Payment is Processing");

    }

    public abstract void makePayment();
}
