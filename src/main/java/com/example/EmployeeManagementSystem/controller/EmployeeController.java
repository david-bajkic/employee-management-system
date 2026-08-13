package com.example.EmployeeManagementSystem.controller;

import com.example.EmployeeManagementSystem.model.Employee;
import com.example.EmployeeManagementSystem.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/employee")

public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping
        public List<Employee> getAllEmployees(){

        return employeeService.getAllEmployees();
    }

    @GetMapping ("/{id}")
        public Employee getById(@PathVariable int id){

        return employeeService.getById(id);
    }

    @PostMapping
        public Employee addEmployee(@RequestBody Employee employee){

        return employeeService.addEmployee(employee);
    }

    @PutMapping ("/{id}")
        public Employee updateEmployee(@PathVariable int id, @RequestBody Employee employee){
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping ("/{id}")
        public void deleteById(@PathVariable int id){

        employeeService.deleteById(id);
    }
}

