package com.employeeManagement.demo.repository;
import com.employeeManagement.demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EmployeeRepository extends JpaRepository<Employee, Long>{

}
