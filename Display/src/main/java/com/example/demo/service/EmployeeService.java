package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repo;

    public void save(Employee employee) {
        repo.save(employee);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public void raiseSalary() {

        List<Employee> employees = repo.findAll();

        for (Employee e : employees) {

            e.setSalary(e.getSalary() + 5000);

            repo.save(e);
        }
    }

}