package com.meher.java.basics;

public class Student {
    int studentID;
    String studentName;
    long studentNumber;
    double studentMarks;

    public void setStudentDetails(int studentid, String sName, long sNumber, double sMarks){
        this.studentID = studentid;
        this.studentName = sName;
        this.studentNumber = sNumber;
        this.studentMarks = sMarks;
    }

    public void displayStudentDetails(){
        System.out.println("Student id is: "+studentID);
        System.out.println("Student Name is: "+studentName);
        System.out.println("Student Number is: "+studentNumber);
        System.out.println("Student Marks is: "+studentMarks);

    }

}

