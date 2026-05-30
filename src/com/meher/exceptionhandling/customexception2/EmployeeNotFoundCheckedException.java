package com.meher.exceptionhandling.customexception2;

public class EmployeeNotFoundCheckedException extends Exception {

    public EmployeeNotFoundCheckedException(String message) {
        super(message);
    }
}