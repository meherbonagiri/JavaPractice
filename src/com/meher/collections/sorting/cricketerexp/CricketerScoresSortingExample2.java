package com.meher.collections.sorting.cricketerexp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CricketerScoresSortingExample2 {
    public static void main(String[] args) {

        List<Cricketer> cricketers = new ArrayList<>();


        cricketers.add(new Cricketer(1624, "Meher Bonagiri", 196));
        cricketers.add(new Cricketer(17, "Rishabh Pant", 159));
        cricketers.add(new Cricketer(16, "Fin Allen", 256));
        cricketers.add(new Cricketer(27, "Ben Stokes", 252));
        cricketers.add(new Cricketer(45, "Hardik Pandya", 96));


        cricketers.sort(Comparator.comparing(Cricketer::getCricketerScore).reversed());

        System.out.println(cricketers.get(0));
        System.out.println(cricketers.get(1));
        System.out.println(cricketers.get(2));
        System.out.println(cricketers.get(3));
        System.out.println(cricketers.get(4));

    }
}
