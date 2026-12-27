package com.zik.employeemanagement.controller;

import com.zik.employeemanagement.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import com.zik.employeemanagement.dto.UpdateEmployeeRequest;
import com.zik.employeemanagement.dto.UpdateEmployeeDepartmentRequest;
import com.zik.employeemanagement.dto.UpdateEmployeeSalaryRequest;
import com.zik.employeemanagement.dto.CreateEmployeeRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;

import java.util.List;
import com.zik.employeemanagement.model.Employee;
import com.zik.employeemanagement.dto.EmployeeResponse;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController{

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<EmployeeResponse> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable int id){
        EmployeeResponse employee  = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @PostMapping
    public Employee createEmployee(@Valid @RequestBody CreateEmployeeRequest request){
        return employeeService.createEmployee(request);
    }


    @PutMapping("/{id}")
    public EmployeeResponse updateEmployee(@PathVariable int id, @RequestBody UpdateEmployeeRequest request){
        return employeeService.updateEmployee(id, request.getSalary(), request.getDepartment());
    }

    @PatchMapping("/{id}/department")
    public EmployeeResponse updateDepartment(
            @PathVariable int id,
            @Valid @RequestBody UpdateEmployeeDepartmentRequest request) {

        return employeeService.updateDepartment(
            id, request.getDepartment()
        );
    }

    @PatchMapping("/{id}/salary")
    public EmployeeResponse updateSalary(
            @PathVariable int id,
            @Valid @RequestBody UpdateEmployeeSalaryRequest request) {

        return employeeService.updateSalary(
            id, request.getSalary()
        );
    }

    @GetMapping("/page")
    public Page<EmployeeResponse> getEmployees(@RequestParam(defaultValue = "0") int page, @RequestParam (defaultValue = "10") int size, @RequestParam (defaultValue = "id") String sortBy, @RequestParam (defaultValue = "asc") String direction){
            return employeeService.getEmployees(page, size, sortBy, direction);
        }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter")
    public Page<EmployeeResponse> filterEmployees(
            @RequestParam String department,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return employeeService.getEmployeesByDepartment(
                department, page, size, sortBy, direction);
    }

    @GetMapping("/search")
    public Page<EmployeeResponse> searchEmployees(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return employeeService.searchEmployees(
                keyword,
                page,
                size,
                sortBy,
                direction
        );
    }

    @GetMapping("/{id}/salary")
    public double getEmployeeSalary(@PathVariable int id){
        return employeeService.getEmployeeSalary(id);
    }
}