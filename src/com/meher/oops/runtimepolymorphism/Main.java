package com.meher.oops.runtimepolymorphism;

public class Main {

    public static void main(String[] args) {

        Vehicle v = new Vehicle();
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        System.out.println("***************************************************");
        v1.horn();
        v1.start();
        System.out.println("***************************************************");
        v2.horn();
        v2.start();
        System.out.println("***************************************************");
    }
}
