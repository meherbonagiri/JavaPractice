package com.meher.exceptionhandling.customexception;

public class EmployeeService {

    public void login(int empId) throws EmployeeNotFoundCheckedException {


        if (empId == 123){
            Employee emp = new Employee("OM", 123);
            System.out.println(emp);

        }
        else{
            throw new EmployeeNotFoundCheckedException("Employee Not Found");
        }
    }
}
