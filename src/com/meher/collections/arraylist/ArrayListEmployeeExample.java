package com.meher.collections.arraylist;

import java.util.ArrayList;
import java.util.List;

public class ArrayListEmployeeExample {

    public static void main(String[] args) {

       List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(102, "Meher", 1000.00));
        employees.add(new Employee(103, "Rishabh", 20000.00));
        employees.add(new Employee(104, "Arjun", 100300.00));
        employees.add(new Employee(105, "Nithin", 5000.00));

        System.out.println("Employee Details");
        System.out.println("_________________");


       for(Employee emp: employees){

           System.out.println(emp);

       }


        employees.remove(2);

        System.out.println("_________________");

        for(Employee emp: employees){

            System.out.println(emp);

        }

        System.out.println("_________________");

        employees.add(new Employee(106, "Sreeja", 57000));

        System.out.println("_________________");

        for(Employee emp: employees){

            System.out.println(emp);

        }

        System.out.println("Total Number of Employees: "+employees.size());

        employees.remove(0);
        employees.remove(1);

        System.out.println("_________________");
        for(Employee emp:employees){
            System.out.println(emp);
        }

        System.out.println("Total Number of Employees: "+employees.size());

        employees.get(0).setSalary(100000);

        System.out.println(employees.get(0));

        for(Employee emp: employees){
            if(emp.getEmpId() == 103){

                emp.setSalary(275);

            }else{
                System.out.println("Employee not Found");
            }
        }

        System.out.println("_________________");
        System.out.println("_________________");
        System.out.println("_________________");

        for(Employee emp: employees) System.out.println(emp);


    }


}
