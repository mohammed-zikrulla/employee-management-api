package com.zik.employeemanagement.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateEmployeeRequest{
    private int id;

    @NotBlank(message="Employee name cannot be blank")
    private String name;
    private String department;
    private Double salary;

    public CreateEmployeeRequest(){
        
    }
    public CreateEmployeeRequest(int id, String name, String department, Double salary){
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;

    }
        public int getId(){
            return id;
        }

        public String getName(){
            return name;
        }

        public String getDepartment(){
            return department;
        }

        public Double getSalary(){
            return salary;
        }

}