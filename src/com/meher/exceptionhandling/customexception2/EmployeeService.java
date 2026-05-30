package com.meher.exceptionhandling.customexception2;

public class EmployeeService {

    public void login(int empId) throws EmployeeNotFoundCheckedException {

        if (empId == 123) {
            Employee emp = new Employee(123, "OM");
            System.out.println(emp);
        } else {
            throw new EmployeeNotFoundCheckedException("Exception");
        }
    }

    public void homepage() {
        System.out.println("Welcome to Home Page");
    }

    public void forgetPwd() {
        System.out.println("Please follow the steps to reset password");
    }
}