package com.meher.oops.abstraction;

public class UPIPayment extends Payment{
    @Override
    public void makePayment() {
        System.out.println("Payment is made by UPI");
    }
}
