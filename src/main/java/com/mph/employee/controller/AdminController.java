package com.mph.employee.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.mph.employee.exception.InvalidContactNumberException;
import com.mph.employee.model.User;
import com.mph.employee.service.AdminService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
public class AdminController
{
	@Autowired
	private AdminService adminService;
	
	
	@GetMapping
	public String adminPage()
	{
		return "admin";
	}
	
	//show addUser form
	@GetMapping("/users/add")
	public String showAddForm(Model model)
	{
		model.addAttribute("user",new User());
		return "addUser";
		
	}
	
	//handle add user
	@PostMapping("/users/add")
	public String addUser(@Valid @ModelAttribute("user") User user,
	                      BindingResult result,
	                      Model model) {
	    if (result.hasErrors()) {
	        model.addAttribute("errorMessage",
	            result.getFieldError("contact").getDefaultMessage());
	        return "addUser";
	    }

	    try {
	        adminService.addUser(user);
	        model.addAttribute("successMessage", "User added successfully!");
	    } catch (InvalidContactNumberException | DataIntegrityViolationException ex) {
	        model.addAttribute("errorMessage", ex.getMessage());
	        return "addUser";
	    }

	    return "addUser";
	}
	
	@GetMapping("/users")
	public String listUsers(Model model)
	{ 
		model.addAttribute("users", adminService.getAllUsers());
		return "admin";
	}
	
	//show editUser form
	@GetMapping("/users/edit/{id}") 
	public String showEditForm(@PathVariable Long id, Model model)
	{
		Optional<User> userOpt = adminService.getUserById(id); 
		if (userOpt.isPresent())
		{
			model.addAttribute("user", userOpt.get()); 
			return "editUser"; // JSP: /WEB-INF/views/edit-user.jsp
		} 
			return "redirect:/admin/users"; // fallback if user not found 
	}
	
	@PostMapping("/users/edit/{id}") 
	public String updateUser(@PathVariable Long id, @ModelAttribute("user") User user)
	{ 
		Optional<User> updated = adminService.updateUser(id, user); 
		return "redirect:/admin/users";
	}
	
//	@GetMapping("/users/delete/{id}") 
//	public String deleteUser(@PathVariable Long id, @RequestParam(defaultValue="0")int page) 
//	{ 
//		adminService.deleteUser(id);
//		return "redirect:/admin/users/all?page="+page; 
//	}
	
	@GetMapping("/users/delete/{username}")
	public String deleteUser(@PathVariable String username, @RequestParam(defaultValue="0")int page)
	{
		System.out.println("it is working");
		adminService.deleteUserOtherMethod(username);
		return "redirect:/admin/users/all?page="+page;
	}
	
	@GetMapping("/users/details")
	public String getUserDetails(@RequestParam("id") Long id, Model model) {
	    Optional<User> userOpt = adminService.getUserById(id);
	    if (userOpt.isPresent()) {
	        model.addAttribute("user", userOpt.get());
	        return "userDetails";
	    } else {
	        model.addAttribute("errorMessage", "User with ID " + id + " does not exist");
	        return "admin"; // still return the same JSP
	    }
	}

	
	@GetMapping("/users/all")
	public String listAllUsers(@RequestParam(defaultValue="0") int page, Model model)
	{
		Page<User> userPage = adminService.getUsersPaginated(page, 10);
		model.addAttribute("userPage",userPage);
		model.addAttribute("currentPage",page);
		return "allUsers";
	}
	
	@PostMapping("/edit/{id}")
	public String updateUser(@PathVariable Long id, @ModelAttribute User user,RedirectAttributes redirectAttributes)
	{
		adminService.updateUser(id,user);
		redirectAttributes.addFlashAttribute("successMessage","Details updated successfully");
		return "redirect:/admin/users/updatedInfo/"+id;
	}
	
	@GetMapping("users/updatedInfo/{id}")
	public String showUpdatedInfo(@PathVariable Long id, Model model,@ModelAttribute("successMessage") String successMessage)
	{
		Optional<User> userOpt = adminService.getUserById(id);
		if(userOpt.isPresent())
		{
			model.addAttribute("user", userOpt.get());
			model.addAttribute("successMessage", successMessage);
			return "updatedInfo";
		}
		else
		{
			model.addAttribute("error","User not found");
			return "admin";
		}
	}
	
	@GetMapping("/logout")
	public String logout(Model model)
	{
	    model.addAttribute("message", "Admin has been logged out. Please log in again.");
	    return "login";
	}

}
