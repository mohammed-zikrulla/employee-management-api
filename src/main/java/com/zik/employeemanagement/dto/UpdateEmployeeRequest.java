package com.zik.employeemanagement.dto;

public class UpdateEmployeeRequest{
    private Double salary;
    private String department;

    public UpdateEmployeeRequest(){
    }
    public Double getSalary(){
        return salary;
    }
    public String getDepartment(){
        return department;
    }

    public void setSalary(Double salary){
        this.salary  = salary;
    }

    public void setDepartment(String department){
        this.department = department;
    }
}