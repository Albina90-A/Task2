package com.example.task2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task2.model.Employee;

public interface Repository extends JpaRepository<Employee, Long> {

}
