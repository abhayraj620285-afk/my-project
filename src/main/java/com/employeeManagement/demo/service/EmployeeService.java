package com.employeeManagement.demo.service;
import com.employeeManagement.demo.model.Employee;
import com.employeeManagement.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public void saveEmployee(Employee emp) {
        repo.save(emp);
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }
}
