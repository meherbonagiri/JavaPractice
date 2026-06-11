package com.meher.collections.linkedlist;


import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {
    public static void main(String[] args) {
        List<String> linkedList = new LinkedList<>();

        linkedList.add("Meher");
        linkedList.add("Rishabh");
        linkedList.add("Sreeja");


        for(String emp: linkedList){
            System.out.println("Employees from the Linked List:" +emp);

        }

        System.out.println("________________");

        linkedList.addFirst("Gautham");
        linkedList.addLast("Yuvraj");
        linkedList.add(2,"Crazy");

        for(String emp: linkedList){
            System.out.println("Updated Employees from the Linked List:" +emp);

        }

        linkedList.removeFirst();
        linkedList.removeLast();

        System.out.println("________________");

        for(String emp: linkedList){
            System.out.println("After Removal from the Linked List:" +emp);

        }




    }



}
