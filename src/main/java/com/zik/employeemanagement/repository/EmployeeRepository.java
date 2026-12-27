package com.zik.employeemanagement.repository;

import com.zik.employeemanagement.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
    Page<Employee> findByDepartmentIgnoreCase(
        String department,
        Pageable pageable
    );
    Page<Employee> findByNameContainingIgnoreCase(
            String keyword,
            Pageable pageable
    );
}