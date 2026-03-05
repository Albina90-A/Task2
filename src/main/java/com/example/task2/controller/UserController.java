package com.example.task2.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.task2.model.EmployeeDetails;
import com.example.task2.model.Role;
import com.example.task2.repository.UserRepository;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
    @Autowired
    UserRepository repo;
	
	@PostMapping
	public EmployeeDetails create(@RequestBody EmployeeDetails emp) {
		return repo.save(emp);
		
	}
	@GetMapping
	public List<EmployeeDetails> get() {
		return repo.findAll();
	}
	
	@DeleteMapping("/{name}")
	public void delete(@PathVariable String name) {
		repo.deleteById(name);
		
	}
	@PutMapping("/{name}")
	public String update(@PathVariable String name,@RequestBody EmployeeDetails emp) {
		Optional<EmployeeDetails> user=repo.findById(name);
		
		if(user.isPresent()) {
			EmployeeDetails u=user.get();
			if(emp.getRole().equals(Role.COACH)) {
				return "cannot update coach";
			}
			u.setName(emp.getName());
			u.setGmail(emp.getGmail());
			u.setPhn(emp.getPhn());
			u.setRole(emp.getRole());
			return "Updated";
		}
		else {
			return "No user found";
		}
	}
}
