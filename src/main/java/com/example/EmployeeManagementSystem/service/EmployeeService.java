package com.example.EmployeeManagementSystem.service;

import com.example.EmployeeManagementSystem.model.Employee;
import com.example.EmployeeManagementSystem.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    public List <Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getById(int id){
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee addEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(int id, Employee employee){
        employee.setId(id);
        return employeeRepository.save(employee);
    }

    public void deleteById(int id){
        employeeRepository.deleteById(id);
    }
}
