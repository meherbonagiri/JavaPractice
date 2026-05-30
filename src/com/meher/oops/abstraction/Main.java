package com.meher.oops.abstraction;

public class Main {

    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();

        p1.paymentStatus();
        p1.makePayment();

        p2.paymentStatus();
        p2.makePayment();
    }
}
