package com.example.employeemanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.exception.ResourceNotFoundException;
import com.example.employeemanagement.repository.EmployeeRepository;
@Service
public class EmployeeService {
	@Autowired
	EmployeeRepository employeeRepository;
public Employee save(Employee employee) {
	 return employeeRepository.save(employee);
	
}
public List<Employee> find(){
	return employeeRepository.findAll();
}


public Employee update(int id,Employee employee) {
  	Employee emp = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException());
  emp.setName(employee.getName());
  emp.setEmail(employee.getEmail());
  emp.setDesignation(employee.getDesignation());
  emp.setPhone(employee.getPhone());
  emp.setSalary(employee.getSalary());
  employeeRepository.save(emp);
  
  	return emp;
}
public void delete(int id) {
	employeeRepository.deleteById(id);
}
}
