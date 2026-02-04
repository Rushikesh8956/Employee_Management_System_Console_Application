package org.example;

import org.example.model.Employee;
import org.example.service.EmployeeService;
import org.example.serviceimpl.EmployeeServiceImpl;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("-----------------------------------------------");
        System.out.println("|    Welcome To Employee Management System    |");
        Scanner sc=new Scanner(System.in);
        boolean isExit=true;
        EmployeeService employeeService=new EmployeeServiceImpl();
        do{
            System.out.println("-----------------------------------------------");
            System.out.println("Please select the operation:");
            System.out.println("1: Add Employee");
            System.out.println("2: View Employee");
            System.out.println("3: View Salary");
            System.out.println("4: Sort Salary");
            System.out.println("5: Remove Employee");
            System.out.println("6: Exit");
            System.out.println("-----------------------------------------------");
            int choice = 0;
            try{
               choice=sc.nextInt();
            }catch (InputMismatchException e){
                System.out.println("Sorry! Invalid Input, PleaseTry again :)");
                sc.next();
                continue;
            }
            switch (choice){
                case 1:
                    Employee employee = new Employee();
                    try {
                        sc.nextLine();
                        while (true) {
                            System.out.println("---Please enter Employee Details to Add Employee---");
                            System.out.println("Enter the Employee Name:");
                            String name = sc.nextLine().trim();

                            if (name.isEmpty()) {
                                System.out.println("Name cannot be empty. Please try again.");
                                continue;
                            }

                            if (!name.matches("[a-zA-Z ]+")) {
                                System.out.println("Name can only contain letters and spaces. Try again.");
                                continue;
                            }
                            employee.setEmpName(name.toUpperCase().trim());
                            break;
                        }

                        System.out.println("Enter the Employee Salary:");
                        employee.setEmpSalary(sc.nextDouble());

                    } catch (Exception e) {
                        System.out.println("Something went wrong..., Please Try again :)");
                        sc.next();
                        continue;
                    }
                    employeeService.addEmployee(employee);
                    break;
                case 2:
                    try{
                        System.out.println("---Please enter Employee Id to View Employee---");
                        System.out.println("Enter the Employee Id:");
                        Employee viewedEmployee = employeeService.viewEmployee(sc.nextInt());
                        if (viewedEmployee==null){
                            System.out.println("Employee is not Present");
                        }else {
                            System.out.println(viewedEmployee);
                        }
                    }catch (Exception e){
                        System.out.println("Something went wrong..., Please Try again :)");
                        sc.next();
                        continue;
                    }
                    break;
                case 3:
                    try{
                        System.out.println("---Please enter Employee Id to get Employee Salary---");
                        System.out.println("Please enter Employee Id:");
                        employeeService.viewSalary(sc.nextInt());
                    }catch (Exception e){
                        System.out.println("Something went wrong..., Please Try again :)");
                        sc.next();
                        continue;
                    }
                    break;
                case 4:
                    try{
                        employeeService.sortSalary();
                    }catch (Exception e){
                        System.out.println("Something went wrong..., Please Try again :)");
                        sc.next();
                        continue;
                    }
                    break;
                case 5:
                    try{
                        System.out.println("---Please enter Employee Id to Remove Employee---");
                        System.out.println("Please enter Employee Id:");
                        employeeService.removeEmployee(sc.nextInt());
                    }catch (Exception e){
                        System.out.println("Something went wrong..., Please Try again :)");
                        sc.next();
                        continue;
                    }
                    break;
                case 6:
                    isExit=false;
                    break;
                default:System.out.println("Sorry! Invalid Option, PleaseTry again :)");
            }
        }while (isExit);
        System.out.println("Thank you!! Visit Again:)");
    }
}