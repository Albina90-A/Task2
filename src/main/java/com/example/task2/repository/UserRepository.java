package com.example.task2.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.task2.model.EmployeeDetails;

public interface UserRepository extends JpaRepository<EmployeeDetails
, String> {
	

}
