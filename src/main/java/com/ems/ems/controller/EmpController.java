package com.ems.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ems.ems.entity.EmpEntity;
import com.ems.ems.service.EmpService;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:5173")
public class EmpController {

    @Autowired
    private EmpService empService;

    // Get all employees
    @GetMapping
    public List<EmpEntity> getAllEmployees() {
        return empService.getAllEmployees();
    }

    // Add employee
    @PostMapping
    public EmpEntity addEmployee(@RequestBody EmpEntity emp) {
        return empService.addEmployees(emp);
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public EmpEntity getEmployeeById(@PathVariable Long id) {
        return empService.getEmployeeById(id);
    }

    // Update employee
    @PutMapping("/{id}")
    public EmpEntity updateEmployee(
            @PathVariable Long id,
            @RequestBody EmpEntity emp) {
        return empService.updateEmployee(id, emp);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        empService.deleteEmployee(id);
    }
}