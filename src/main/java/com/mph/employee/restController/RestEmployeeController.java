package com.mph.employee.restController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mph.employee.model.User;
import com.mph.employee.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class RestEmployeeController
{
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/all")
	public List<User> getAllEmployees()
	{
		List<User> users = employeeService.fetchUsersInParallel();
		
		return users;
		
	}
}
