package com.example.demo.runner;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@Component
public class ConsoleRunner implements CommandLineRunner {

    @Autowired
    EmployeeService service;

    @Override
    public void run(String... args) throws Exception {

        Scanner sc = new Scanner(System.in);

        boolean status = true;

        while (status) {

            System.out.println("\n1 - CREATE");
            System.out.println("2 - DISPLAY");
            System.out.println("3 - RAISE SALARY");
            System.out.println("4 - EXIT");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                sc.nextLine();

                System.out.print("Enter Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Age : ");
                int age = sc.nextInt();

                sc.nextLine();

                System.out.println("Designation");
                System.out.println("Programmer");
                System.out.println("Manager");
                System.out.println("Tester");

                System.out.print("Enter Designation : ");

                String designation = sc.nextLine();

                double salary = 0;

                if (designation.equalsIgnoreCase("Programmer")) {

                    salary = 25000;

                } else if (designation.equalsIgnoreCase("Manager")) {

                    salary = 30000;

                } else if (designation.equalsIgnoreCase("Tester")) {

                    salary = 20000;

                }

                Employee emp = new Employee(name, age, designation, salary);

                service.save(emp);

                System.out.println("Employee Saved.");

                break;

            case 2:

                List<Employee> list = service.getAll();

                for (Employee e : list) {

                    System.out.println("----------------------------");

                    System.out.println("Name : " + e.getName());
                    System.out.println("Age : " + e.getAge());
                    System.out.println("Designation : " + e.getDesignation());
                    System.out.println("Salary : " + e.getSalary());

                }

                break;

            case 3:

                service.raiseSalary();

                System.out.println("Salary Raised.");

                break;

            case 4:

                status = false;

                System.out.println("Application Closed.");

                break;

            default:

                System.out.println("Invalid Choice.");

            }

            if (status) {

                System.out.print("\nDo you want to continue? (yes/no): ");

                String ans = sc.next();

                if (ans.equalsIgnoreCase("no")) {

                    status = false;

                }

            }

        }

        sc.close();

    }

}