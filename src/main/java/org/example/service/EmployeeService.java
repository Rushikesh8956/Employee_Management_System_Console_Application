package org.example.service;

import org.example.model.Employee;

public interface EmployeeService {
    public void addEmployee(Employee employee);
    public Employee viewEmployee(int empId);
    public void viewSalary(int empId);
    public void sortSalary();
    public void removeEmployee(int empId);
}
