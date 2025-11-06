package com.example.demo.service;

import java.util.List;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.Employee;
import com.example.demo.repo.EmployeeRepo;

@Service
public class EmployeeService {
	private final EmployeeRepo employeeRepo;

	private static final Logger log = LoggerFactory.getLogger(EmployeeService.class); // logger instance

	@Autowired
	public EmployeeService(EmployeeRepo employeeRepo) {
		super();
		this.employeeRepo = employeeRepo; // This is Dependency Injection, meaning we don’t create objects manually —
											// Spring provides them.what 
	}

	public Employee addEmployee(Employee employee) {
		log.info("Creating employee with email: {} ", employee.getEmail()); // logger returning a employee email
		employee.setEmployeeCode(UUID.randomUUID().toString());
		return employeeRepo.save(employee);
	}

	public List<Employee> findAllEmployees() {
		log.info("List of all employees : {}");
		return employeeRepo.findAll();
	}

	public Employee updateEmployee(Employee employee) {
		log.info("Updating employee with id {} ", employee.getId());
		return employeeRepo.save(employee);
	}

	public Employee findEmployeeById(Long id) {
		log.info("Employee with id {} ", id);
		return employeeRepo.findEmployeeById(id)
				.orElseThrow(() -> new UserNotFoundException("User id " + id + " was not found"));
	}

	public void deleteEmployee(Long id) {
		log.info("Deleting employee with id {} ", id);
		employeeRepo.deleteEmployeeById(id);
	}
}
