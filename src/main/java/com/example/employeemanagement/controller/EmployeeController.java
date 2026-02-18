package com.example.employeemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanagement.entity.Employee;
import com.example.employeemanagement.service.EmployeeService;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeService service;
	@PostMapping("/employees")
	public Employee save(@RequestBody Employee employee ) {
		return service.save(employee);
	}
	@GetMapping("/getall")
	public List<Employee> find(){
		return service.find();
	}
	@PutMapping("/{id}")
	public Employee update(@PathVariable("id") int id,@RequestBody Employee employee ) {
		return service.update(id, employee);
	}
	@DeleteMapping("/delete{id}")
	public void delete(@PathVariable("id") int id) {
		service.delete(id);
	}
}
