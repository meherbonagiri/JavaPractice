package com.meher.exceptionhandling.customexception;

public class Main {

    public static void main(String[] args) {

        EmployeeService e1 = new EmployeeService();

        try {
            e1.login(111);
        } catch (EmployeeNotFoundCheckedException e) {
            System.out.println(e.getMessage());
        }
    }


}
