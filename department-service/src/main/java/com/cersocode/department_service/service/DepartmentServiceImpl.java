package com.cersocode.department_service.service;

import com.cersocode.department_service.entity.Department;
import com.cersocode.department_service.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService{

    @Autowired
    private DepartmentRepository departmentRepository;



    @Override
    public Department saveDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Department getDepartmentById(Long departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id " + departmentId));
    }
    @Override
    public List<Department> getAllDepartments() {
        System.out.println(departmentRepository.findAll());
        return departmentRepository.findAll();

    }

}
