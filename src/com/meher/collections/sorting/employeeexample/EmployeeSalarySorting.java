package com.meher.collections.sorting.employeeexample;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeSalarySorting {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(15000.00, 123, "Meher"));
        employees.add(new Employee(16000.00, 124, "Rishabh"));
        employees.add(new Employee(808000.00, 125, "Sreeja"));
        employees.add(new Employee(18000.00, 126, "Nithin"));
        employees.add(new Employee(99000.00, 127, "Arjun"));
        employees.add(new Employee(20000.00, 128, "Drawin"));

        Employee highestEmployee = employees.stream().max(Comparator.comparing(Employee::getEmpSalary)).get();
        Employee lowestEmployee = employees.stream().min(Comparator.comparing(Employee::getEmpSalary)).get();
        Employee secondHighest = employees.stream().sorted(Comparator.comparing(Employee ::getEmpSalary).reversed()).skip(1).findFirst().get();

        System.out.println(highestEmployee);
        System.out.println(lowestEmployee);
        System.out.println(secondHighest);

        /*for(Employee emp:employees){
            System.out.println(emp);
        }

        Employee empHighestSalary = employees.get(0);
        Employee secondEmpHighestSalary = employees.get(0);

        for(Employee emp: employees){

            if(emp.getEmpSalary() > empHighestSalary.getEmpSalary()){
                secondEmpHighestSalary = empHighestSalary;
                empHighestSalary = emp;
            } else if (emp.getEmpSalary() > secondEmpHighestSalary.getEmpSalary() && emp.getEmpSalary() < empHighestSalary.getEmpSalary())
            {

                secondEmpHighestSalary = emp;

            }


        }

        System.out.println("Highest Salary: "+empHighestSalary);
        System.out.println("Second Highest Salary: "+secondEmpHighestSalary); */


    }


}
