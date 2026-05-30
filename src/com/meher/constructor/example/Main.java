package com.meher.constructor.example;

public class Main {

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 850.50, true);
        Product p2 = new Product(102, "Iphone", 899.50, true);
        Product p3 = new Product(103, "Watch", 245.50, true);

        p1.displayProductDetails();
        p2.displayProductDetails();
        p3.displayProductDetails();
    }
}
