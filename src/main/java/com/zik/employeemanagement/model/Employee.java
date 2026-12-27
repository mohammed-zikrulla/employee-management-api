package com.zik.employeemanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;


@Entity
@Table(name = "employees")
public class Employee{

   @Id
   private int id;
   
   @Column(name = "name")
   private String name;

   @Column(name = "department")
   private String department;

   @Column(name = "salary")
   private double salary;

   public Employee(int id, String name, String department, double salary){
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
   }

   public Employee(){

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
   public double getSalary(){
    return salary;
   }
   public void setId(int id){
    this.id = id;
   }
   public void setName(String name){
    this.name = name;
   }
   public void setDepartment(String department){
    this.department = department;
   }
   public void setSalary(double salary){
    this.salary = salary;
   }
}