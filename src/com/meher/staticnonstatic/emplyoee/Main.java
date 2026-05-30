package com.meher.staticnonstatic.emplyoee;

public class Main {
    public static void main(String[] args) {
        Employee.companyName = "Comerica Bank";
        Employee.companyLocation = "Frisco, TX";

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        e1.setEmployeeId(1624);
        e1.setEmployeeName("Meher Bonagiri");
        e1.setSalary(1000L);
        System.out.println(e1.getEmployeeId());
        System.out.println(e1.getSalary());
        System.out.println(e1.getEmployeeName());
        System.out.println(Employee.companyName);
        System.out.println(Employee.companyLocation);
        System.out.println("**************************************************************************************");




        e2.setEmployeeId(1717);
        e2.setEmployeeName("Rishabh Pant");
        e2.setSalary(100000L);
        System.out.println(e2.getEmployeeId());
        System.out.println(e2.getSalary());
        System.out.println(e2.getEmployeeName());
        System.out.println(Employee.companyName);
        System.out.println(Employee.companyLocation);
        System.out.println("**************************************************************************************");

        e3.setEmployeeId(2416);
        e3.setEmployeeName("Arjun");
        e3.setSalary(10000L);
        System.out.println(e3.getEmployeeId());
        System.out.println(e3.getSalary());
        System.out.println(e3.getEmployeeName());
        System.out.println(Employee.companyName);
        System.out.println(Employee.companyLocation);
        System.out.println("**************************************************************************************");
    }
}


