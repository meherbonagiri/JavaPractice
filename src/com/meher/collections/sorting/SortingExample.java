package com.meher.collections.sorting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingExample {

    public static void main(String[] args) {

        List<Integer> ar= new ArrayList<>();

        ar.add(12);
        ar.add(112);
        ar.add(122);
        ar.add(2);
        ar.add(1562);
        ar.add(122);
        ar.add(128);
        System.out.println(ar);

        Collections.sort(ar);

        System.out.println(ar);

        Collections.reverse(ar);

        System.out.println(ar);







    }
}
