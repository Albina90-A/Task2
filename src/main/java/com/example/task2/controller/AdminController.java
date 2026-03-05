package com.example.task2.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.task2.model.Employee;
import com.example.task2.model.Role;
import com.example.task2.repository.Repository;

@RestController
@RequestMapping("/api/v1")
public class AdminController {
	
	@Autowired
	Repository repo;
	
	@PostMapping("/register")
	public Employee register(@RequestBody Employee emp) {
		 return repo.save(emp);
	}
	@PostMapping("/login")
	public String login(@RequestBody Employee emp) {
		Optional<Employee> euser=repo.findById(emp.getEmpid());
		   if(euser.isPresent()) {
			   Employee dbuser=euser.get();
			  
			   
			   if(dbuser.getPass().equals(emp.getPass()) && !emp.getRole().equals(Role.TRAINEE)) {
				   return "Login Successfull";
				
			   }
			   else {
				   return "password not correct";
			   }
		   }
		   else {
			   return "username not present";
		   }
	}

}
