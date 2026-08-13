package com.example.EmployeeManagementSystem.service;

import com.example.EmployeeManagementSystem.model.Department;
import com.example.EmployeeManagementSystem.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository){
        this.departmentRepository = departmentRepository;
    }

    public List <Department> getAllDepartments(){

        return departmentRepository.findAll();
    }

    public Department getById(int id){

        return departmentRepository.findById(id).orElse(null);
    }

    public Department addDepartment(Department department){
        return departmentRepository.save(department);
    }

    public Department updateDepartment(int id, Department department){
        department.setId(id);
        return departmentRepository.save(department);
    }

    public void deleteById(int id){
        departmentRepository.deleteById(id);
    }
}
