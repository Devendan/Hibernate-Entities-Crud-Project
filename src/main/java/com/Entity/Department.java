package com.Entity;


import java.util.*;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Department {
	
	@Id
	@GeneratedValue (strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column
	private String name;
	
	@OneToMany (mappedBy="Depart", cascade=CascadeType.ALL ,orphanRemoval=true)
	private List<Employee>employees;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Employee> getEmployee() {
		return employees;
	}
	public void setEmployee(List<Employee> employee) {
		this.employees = employee;
	}
	
/*	public void addEmployee(Employee emp) {
		employees.add(emp);
		emp.setDepart(this);
	}
	
	public void removeEmployee(Employee emp) {
		employees.remove(emp);
		emp.setDepart(null);
	}*/
	
	

}
