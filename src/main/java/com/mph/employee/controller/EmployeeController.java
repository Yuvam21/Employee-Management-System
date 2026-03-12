package com.mph.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mph.employee.model.User;
import com.mph.employee.service.EmployeeService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/employee")
public class EmployeeController
{
	@Autowired
	private EmployeeService employeeService;
	
//	@GetMapping
//	public String listEmployees(Model model)
//	{
//		List<User> employees = employeeService.getAllEmployees();
//		model.addAttribute("employees", employees);
//		return "employee";
//	}
	
	@GetMapping
	public String fetchUsers(Model model)
	{
		List<User> users = employeeService.fetchUsersInParallel();
		model.addAttribute("employees",users);
		return "employee";
	}
	
	@GetMapping("/logout")
	public String logout(Model model)
	{
		model.addAttribute("message", "You have been logged out. Please log in again.");
        return "login";
	}
}
