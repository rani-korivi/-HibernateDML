package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
// your class name is not matching with table name  it gives error table doesn't exist 
//your mapping exactly not same we annotate a @Table 
@Table(name = "Employees")
public class Employee {
	@Id
	//auto increment for generated value
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	//feild list columns names are not matching with table columns 
	// we annotate a @Column
	@Column(name = "id")
private int employeeId;
	
	@Column(name = "name")
private String employeeName;
	
	@Column(name="salary")
private int salary;

public Employee() {
	
}

public Employee(int employeeId, String employeeName, int salary) {
	super();
	this.employeeId = employeeId;
	this.employeeName = employeeName;
	this.salary = salary;
}
// we want to print without id don't select id using constructor fields

public Employee(String employeeName, int salary) {
	super();
	this.employeeName = employeeName;
	this.salary = salary;
}

public int getEmployeeId() {
	return employeeId;
}

public void setEmployeeId(int employeeId) {
	this.employeeId = employeeId;
}

public String getEmployeeName() {
	return employeeName;
}

public void setEmployeeName(String employeeName) {
	this.employeeName = employeeName;
}

public int getSalary() {
	return salary;
}

public void setSalary(int salary) {
	this.salary = salary;
}


}