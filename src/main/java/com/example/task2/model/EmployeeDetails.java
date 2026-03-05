package com.example.task2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class EmployeeDetails {
	@Id
	private String name;
	private String gmail;
	private Long phn;
	private Role role;
	
	public EmployeeDetails() {}
	public EmployeeDetails(String name, String gmail, Long phn, Role role) {
		super();
		this.name = name;
		this.gmail = gmail;
		this.phn = phn;
		this.role = role;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGmail() {
		return gmail;
	}
	public void setGmail(String gmail) {
		this.gmail = gmail;
	}
	public Long getPhn() {
		return phn;
	}
	public void setPhn(Long phn) {
		this.phn = phn;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	

}
