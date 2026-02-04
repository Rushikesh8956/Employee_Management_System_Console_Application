package org.example.serviceimpl;

import org.example.model.Employee;
import org.example.service.EmployeeService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class EmployeeServiceImpl implements EmployeeService {

    List<Employee> employeeList=new ArrayList<>();

    @Override
    public void addEmployee(Employee employee) {
        Random rand = new Random();
        employee.setEmpId(rand.nextInt(1000,10000));
        boolean isAdd = false;
        if (employee.getEmpSalary()>0){
             isAdd= employeeList.add(employee);
        }
        if (isAdd){
            System.out.println(employee);
            System.out.println("Employee Added Sucessfully...");
        }else{
            System.out.println("Sorry! Failed, Try again :)");
        }
    }

    @Override
    public Employee viewEmployee(int empId) {
        return employeeList.stream()
                .filter(e -> e.getEmpId() == empId)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void viewSalary(int empId) {
        for (Employee employee : employeeList) {
            if (employee.getEmpId() == empId) {
                System.out.println("Id:"+employee.getEmpId()+" Salary:"+employee.getEmpSalary());
            }
        }
    }

    @Override
    public void sortSalary() {
        employeeList.stream()
                .sorted(Comparator.comparing(Employee::getEmpSalary))
                .collect(Collectors.toList())
                .forEach(System.out::println);
    }

    @Override
    public void removeEmployee(int empId) {
        boolean removed = employeeList.removeIf(e -> e.getEmpId() == empId);
        if(removed){
            System.out.println("Employee removed Sucessfully...");
        }else {
            System.out.println("Employee is not Found");
        }
    }
}
