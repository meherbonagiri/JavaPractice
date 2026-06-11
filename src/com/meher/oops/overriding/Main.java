package com.meher.oops.overriding;

public class Main {

    public static void main(String[] args) {

        Dog d1 = new Dog();
        Animal a1 = new Animal();

        d1.makeSound();
        d1.notHumans();

        a1.makeSound();
        a1.notHumans();
    }
}
