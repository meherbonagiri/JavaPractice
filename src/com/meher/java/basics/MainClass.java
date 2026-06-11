package com.meher.java.basics;

import com.meher.java.basics.Student;

class MainClass{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.setStudentDetails(123,"Meher", 2017364216L, 931.0);
        s2.setStudentDetails(248,"Rishabh", 9133168495L, 971.0);

        s1.displayStudentDetails();
        s2.displayStudentDetails();
    }
}