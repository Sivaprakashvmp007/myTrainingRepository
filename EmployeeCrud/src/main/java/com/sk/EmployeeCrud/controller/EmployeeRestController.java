package com.sk.EmployeeCrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sk.EmployeeCrud.entity.Employee;
import com.sk.EmployeeCrud.service.EmployeeService;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

	@Autowired
	private EmployeeService employeeService;

	@GetMapping("/employees")
	public List<Employee> employeeList() throws Exception {
		// List<Employee>empList = new ArrayList<Employee>();
		// employeeService.getAllEmployee();
		return employeeService.getAllEmployee();

	}
//sk
//	@GetMapping("/employee/{empId}")
//	public ResponseEntity<String> getOneEmployee(@PathVariable int empId) {
//		Employee employee = employeeService.getAnEmployee(empId);
//		return ResponseEntity.ok("Please find the Employee details: "+employee);
//	}

	@GetMapping("/employee/{empId}")
	public Employee getOneEmployee(@PathVariable int empId) {
		return employeeService.getAnEmployee(empId);

	}

	@PostMapping("/employee")
	public String saveEmployee(@RequestBody Employee employee) {
		employeeService.saveEmployee(employee);

		int empId = employee.getEmployeeId();
		return "Employee record added successfully with EmployeeId: " + empId;

	}

	@PutMapping("/employee")
	public String updateEmployee(@RequestBody Employee employee) {
		employeeService.updateEmployee(employee);
		return "Employee record updated successfully..";

	}

	@DeleteMapping("/employee/{empId}")
	public String deleteEmployee(@PathVariable int empId) throws Exception {

		try {
			employeeService.deleteEmployee(empId);
		} catch (Exception e) {
			throw new Exception("Employee ID not found");
		}
		return "Employee Id got deleted";

	}

}
