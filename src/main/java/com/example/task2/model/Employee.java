package com.example.task2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	
	@Id
	private Long empid;
	private String pass;
	private Role role;
	
	public Employee() {}
	
	public Employee(Long empid, String pass, Role role) {
		super();
		this.empid = empid;
		this.pass = pass;
		this.role = role;
	}
	public Long getEmpid() {
		return empid;
	}
	public void setEmpid(Long empid) {
		this.empid = empid;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	
	
	

}
