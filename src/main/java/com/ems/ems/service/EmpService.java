package com.ems.ems.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.ems.entity.EmpEntity;
import com.ems.ems.repository.EmpRepository;

@Service
public class EmpService {

    @Autowired
    private EmpRepository empRepo;
    private EmpEntity empEntity;

    // Get all employees

    public List<EmpEntity> getAllEmployees() {
        return empRepo.findAll();
    }

    // Add employee

    public EmpEntity addEmployees(EmpEntity emp) {
        return empRepo.save(emp);
    }

    // Get employee by id

    public EmpEntity getEmployeeById(Long id) {
        return empRepo.findById(id).orElse(null);
    }

    // Update employee by id

    public EmpEntity updateEmployee(Long id, EmpEntity emp) {
        EmpEntity existingEmp = empRepo.findById(id).orElse(null);
        if (existingEmp != null) {
            existingEmp.setFirstName(emp.getFirstName());
            existingEmp.setLastName(emp.getLastName());
            existingEmp.setEmail(emp.getEmail());
            existingEmp.setPhone(emp.getPhone());
            existingEmp.setDepartment(emp.getDepartment());
            return empRepo.save(existingEmp);
        }
        return null;
    }

    // Delete employee by id

    public void deleteEmployee(Long id) {
        empRepo.deleteById(id);
    }

}
