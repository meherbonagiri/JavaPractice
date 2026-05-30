package com.meher.exceptionhandling.customexception;

public class EmployeeNotFoundCheckedException extends Exception{

    public EmployeeNotFoundCheckedException(String message) {
        super(message);
    }
}
