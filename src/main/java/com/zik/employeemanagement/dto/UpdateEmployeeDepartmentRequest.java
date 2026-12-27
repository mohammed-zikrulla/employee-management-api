package com.zik.employeemanagement.dto;
import jakarta.validation.constraints.NotBlank;

public class UpdateEmployeeDepartmentRequest{
    @NotBlank(message = "Department cannot be blank")
    private String department;

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}