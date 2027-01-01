package com.sk.EmployeeCrud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sk.EmployeeCrud.dao.EmployeeDao;
import com.sk.EmployeeCrud.entity.Employee;
import com.sk.EmployeeCrud.repository.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeDao employeeDao;
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public List<Employee> getAllEmployee() throws Exception {
		
		return employeeRepository.findAll();
		//return employeeDao.getAllEmployee();
	}

	@Override
	public Employee getAnEmployee(int empId) {
		
		//return employeeDao.getAnEmployee(empId);
//		Optional<Employee> result = employeeRepository.findById(empId);
//		
//		Employee employee = null;
//		
//		if(result.isPresent()) {
//			employee = result.get();
//		}
		 Optional<Employee> employee = employeeRepository.findById(empId);
		 
		 Employee result = null;
		 
		 if(employee.isPresent()){
			 result = employee.get();
		 }
		 else {
			 throw new RuntimeException("Employee Id Not found: "+empId);
		 }
		 return result;
	}

	//@Transactional -- no need for @Transactional annotation if u extend JpaRepo(all transactions are managed by JPA)
	@Override
	public Employee saveEmployee(Employee employee) {
		// TODO Auto-generated method stub
		//return employeeDao.saveEmployee(employee);
		
		return employeeRepository.save(employee);
	}

	@Transactional
	@Override
	public Employee updateEmployee(Employee employee) {
		
		return employeeDao.updateEmployee(employee);
		
	}

	@Override
	//@Transactional
	public void deleteEmployee(int empId) {
		
		//return employeeDao.deleteEmployee(empId);
		 employeeRepository.deleteById(empId);
		
	}

}
