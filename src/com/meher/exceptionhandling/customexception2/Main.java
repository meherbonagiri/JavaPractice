package com.meher.exceptionhandling.customexception2;

public class Main {

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();

        try {
            employeeService.login(345);
            employeeService.homepage();
        } catch (EmployeeNotFoundCheckedException e) {
            System.out.println(e.getMessage());
            employeeService.forgetPwd();
        }
    }
}