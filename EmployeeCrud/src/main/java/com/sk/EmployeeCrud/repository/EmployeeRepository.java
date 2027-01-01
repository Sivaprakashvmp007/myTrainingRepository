package com.sk.EmployeeCrud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sk.EmployeeCrud.entity.Employee;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
}
