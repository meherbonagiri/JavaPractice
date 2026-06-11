package com.meher.oops.overriding;

public class Dog extends Animal{

    @Override
    public void makeSound() {
        super.makeSound();

        System.out.println("Dog makes Sound by Barking");
    }
}
