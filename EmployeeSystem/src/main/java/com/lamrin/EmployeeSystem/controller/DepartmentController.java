package com.lamrin.EmployeeSystem.controller;

import com.lamrin.EmployeeSystem.entity.Department;
import com.lamrin.EmployeeSystem.entity.Employee;
import com.lamrin.EmployeeSystem.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/dpt")
public class DepartmentController {

    @Autowired
    DepartmentRepository repo;

    @GetMapping
    public List<Department> getDepartment(){
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public String getDepartment(@PathVariable int id) {
        Optional<Department> obj = repo.findById(id);
        if(obj.isPresent()){return "Employee is found";}
        else{return "Not found.";}
    }

    @PostMapping
    public Department addDepartment(@RequestBody Department obj) {
        return repo.save(obj);
    }
}
