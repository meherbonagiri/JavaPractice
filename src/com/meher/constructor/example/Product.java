package com.meher.constructor.example;

public class Product {

    int productId;
    String productName;
    double price;
    boolean available;

    public Product(int i, String laptop, double v, boolean b) {
        this.productId = i;
        this.productName = laptop;
        this.price = v;
        this.available = b;
    }

    public void displayProductDetails(){

        System.out.println(productId);
        System.out.println(productName);
        System.out.println(price);
        System.out.println(available);

    }
}
