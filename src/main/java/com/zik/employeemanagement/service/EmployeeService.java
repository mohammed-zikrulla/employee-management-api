package com.zik.employeemanagement.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.zik.employeemanagement.model.Employee;
import com.zik.employeemanagement.dto.EmployeeResponse;
import com.zik.employeemanagement.repository.EmployeeRepository;
import org.springframework.transaction.annotation.Transactional;
import com.zik.employeemanagement.exception.EmployeeNotFoundException;
import com.zik.employeemanagement.dto.CreateEmployeeRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.util.Set;
import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmployeeService{

    private final EmployeeRepository employeeRepository;
    
    private static final Logger logger =
        LoggerFactory.getLogger(EmployeeService.class);

    private static final Set<String> ALLOWED_SORT_FIELDS =
        Set.of("id", "name", "salary", "department");

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeResponse> getAllEmployees(){
        logger.info("Fetching all employees");
        logger.debug("DEBUG: Employee retrieval started");
        return employeeRepository.findAll().stream().map((employee)-> new EmployeeResponse(employee.getId(), employee.getName(), employee.getDepartment())).toList();
    }

    public EmployeeResponse getEmployeeById(int id) {
        logger.info("Fetching employee with ID: {}", id);
        return employeeRepository.findById(id).map(employee-> new EmployeeResponse(employee.getId(), employee.getName(), employee.getDepartment())).orElseThrow(()-> new EmployeeNotFoundException("Employee Not found with ID: " + id));
    }

    @Transactional
    public EmployeeResponse updateEmployee(int id, Double salary, String department){
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee Not Found with ID: " + id));
        if(salary != null){
            employee.setSalary(salary);
        }
        if(department != null){
            employee.setDepartment(department);
        }
            logger.info("Successfully updated employee with ID: {}", id);
            return new EmployeeResponse(
            employee.getId(),
            employee.getName(),
            employee.getDepartment()
        );
    }

    @Transactional
    public EmployeeResponse updateDepartment(int id, String department) {

        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(
                "Employee Not Found with ID: " + id
            ));

        employee.setDepartment(department);

        logger.info("Updated department for employee ID: {}", id);

        return new EmployeeResponse(
            employee.getId(),
            employee.getName(),
            employee.getDepartment()
        );
    }

    @Transactional
    public EmployeeResponse updateSalary(int id, Double salary) {

        Employee employee = employeeRepository.findById(id)
            .orElseThrow(() -> new EmployeeNotFoundException(
                "Employee Not Found with ID: " + id
            ));

        employee.setSalary(salary);

        logger.info("Updated salary for employee ID: {}", id);

        return new EmployeeResponse(
            employee.getId(),
            employee.getName(),
            employee.getDepartment()
        );
    }

    @Transactional
    public Employee createEmployee(CreateEmployeeRequest request){
            Employee employee = new Employee(
            request.getId(),
            request.getName(),
            request.getDepartment(),
            request.getSalary()
        );

        return employeeRepository.save(employee);
    }

    public Page<EmployeeResponse> getEmployees(int page, int size, String sortBy, String direction) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100");
        }

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sort field: " + sortBy);
        }

        String normalizedDirection = direction.toLowerCase(Locale.ROOT);

            if (!normalizedDirection.equals("asc")
            && !normalizedDirection.equals("desc")) {
            throw new IllegalArgumentException(
                    "Invalid sort direction");
            }

        Sort.Direction sortDirection = normalizedDirection.equals("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection , sortBy));
        return employeeRepository.findAll(pageable).map((employee)-> new EmployeeResponse(employee.getId(), employee.getName(), employee.getDepartment()));
    }

    public Page<EmployeeResponse> getEmployeesByDepartment(
        String department,
        int page,
        int size,
        String sortBy,
        String direction) {

        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException(
                    "Department cannot be blank");
        }

        if (page < 0) {
            throw new IllegalArgumentException(
                    "Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100");
        }

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sort field: " + sortBy);
        }

        String normalizedDirection =
                direction.toLowerCase(Locale.ROOT);

        if (!normalizedDirection.equals("asc")
                && !normalizedDirection.equals("desc")) {
            throw new IllegalArgumentException(
                    "Invalid sort direction");
        }

        Sort.Direction sortDirection =
                normalizedDirection.equals("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        return employeeRepository.findByDepartmentIgnoreCase(
                department,
                pageable
        ).map((employee)-> new EmployeeResponse(employee.getId(), employee.getName(), employee.getDepartment()));
    }

    public Page<EmployeeResponse> searchEmployees(
        String keyword,
        int page,
        int size,
        String sortBy,
        String direction) {

        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Search keyword cannot be blank");
        }

        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }

        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sort field: " + sortBy);
        }

        String normalizedDirection = direction.toLowerCase(Locale.ROOT);

        if (!normalizedDirection.equals("asc")
                && !normalizedDirection.equals("desc")) {
            throw new IllegalArgumentException("Invalid sort direction");
        }

        Sort.Direction sortDirection =
                normalizedDirection.equals("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        return employeeRepository.findByNameContainingIgnoreCase(
                keyword.trim(),
                pageable
        ).map((employee)-> new EmployeeResponse(employee.getId(), employee.getName(), employee.getDepartment()));
    }

    public void deleteEmployee(int id) {

    Employee employee = employeeRepository.findById(id)
        .orElseThrow(() ->
            new EmployeeNotFoundException(
                "Employee not found with ID: " + id
            )
        );

    employeeRepository.delete(employee);
}

    public double getEmployeeSalary(int id){
        Employee employee = employeeRepository.findById(id).orElseThrow(()-> new EmployeeNotFoundException("Employee not found with ID: " + id));
        return employee.getSalary();
    }
}