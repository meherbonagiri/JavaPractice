package com.meher.collections.sorting.studentexp;

import java.util.ArrayList;
import java.util.List;

public class StudentMarksAnalysis {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(6868, "Meher B", 94.00));
        students.add(new Student(6869, "Sreeja M", 91.00));
        students.add(new Student(6870, "Drawin B", 92.00));
        students.add(new Student(6871, "Aadya B", 83.00));
        students.add(new Student(6872, "Nithin B", 100.00));
        students.add(new Student(68673, "Rishabh", 49.00));

        System.out.println("All Students List");

        for(Student stu:students){
            System.out.println(stu);
        }

        System.out.println("______________________________________________________________");

        Student highestStudentMarks = students.get(0);

        for(Student stu:students){

            if(stu.getStudentMarks() > highestStudentMarks.getStudentMarks()){

                highestStudentMarks = stu;
            }
        }

        System.out.println("Highest Marks: " +highestStudentMarks);

    }
}
