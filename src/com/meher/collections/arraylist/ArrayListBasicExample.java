package com.meher.collections.arraylist;

import java.util.ArrayList;
import java.util.List;

public class ArrayListBasicExample {
    public static void main(String[] args) {

        List<String> ar = new ArrayList<>();

        ar.add("Meher");
        ar.add("Rishabh");
        ar.add("Arjun");
        ar.add("Virat");
        ar.add("Rohit");

        System.out.println(ar.get(0));
        System.out.println(ar.get(1));
        System.out.println(ar.get(2));
        System.out.println(ar.get(3));
        System.out.println(ar.get(4));
        System.out.println("_________________________________________");

        ar.remove(4);

        for(String name:ar){
            System.out.println(name);
        }
        System.out.println("_________________________________________");
        System.out.println(ar.size());
        System.out.println(ar.isEmpty());

        System.out.println("_________________________________________");

        ar.add(3, "Meher Bonagiri");

        for(String name:ar){
            System.out.println(name);
        }


    }
}
