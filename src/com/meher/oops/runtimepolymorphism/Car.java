package com.meher.oops.runtimepolymorphism;

public class Car extends Vehicle{

    @Override
    public void start() {

        System.out.println("Car Starts with Key Insertion");

    }

    @Override
    public void horn() {
        super.horn();
        System.out.println("Car Starts with light horn");
    }
}

