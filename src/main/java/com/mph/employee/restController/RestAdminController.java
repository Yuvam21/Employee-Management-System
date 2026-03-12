package com.mph.employee.restController;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mph.employee.DTO.ErrorResponse;
import com.mph.employee.DTO.UserResponse;
import com.mph.employee.exception.InvalidContactNumberException;
import com.mph.employee.model.User;
import com.mph.employee.service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class RestAdminController
{
	@Autowired
	private AdminService adminService;
	
	@GetMapping("/users")
	public List<User> getAllUsers()
	{
		return adminService.getAllUsers();
	}
	
	@PostMapping("/add")
	public Object addUser(@RequestBody User user)
	{
		try {
		User newUser = adminService.addUser(user);
		return newUser;
		} catch(InvalidContactNumberException|DataIntegrityViolationException ex){
			return new ErrorResponse("Failed to add user",ex.getMessage());
		}
	}
	
	@PutMapping("/edit/{id}")
	public Object updateUser(@PathVariable Long id, @RequestBody User user)
	{
		try {
			Optional<User> updatedUser = adminService.updateUser(id, user);
			if(updatedUser.isPresent())
			{
				return updatedUser.get();
			}
			else
			{
				return new ErrorResponse("Failed to update user", "User with userId "+id+" not found");
			}
		}catch(Exception ex)
		{
			return new ErrorResponse("Failed to update user",ex.getMessage());
		}
	}
	
	@GetMapping("/user/{id}")
	public Object getDetails(@PathVariable Long id)
	{
		Optional<User> getUser = adminService.getUserById(id);
		if(getUser.isPresent())
		{
			User u = getUser.get();
			UserResponse userResponse = new UserResponse(
				    u.getId(),
				    u.getName(),
				    u.getEmail(),
				    u.getContact(),
				    u.getDepartment().toString(),
				    u.getDesignation(),
				    u.getRole().toString()
				);
			return userResponse;	
		}
		else
		{
			return "User with id: "+id+" not found";
		}
	}
	
	@DeleteMapping("/delete/{username}")
	public String deleteUser(@PathVariable String username)
	{
		try {
			adminService.deleteUserOtherMethod(username);
			return "User "+ username +" deleted successfully!";
		}
		catch(Exception ex)
		{
			return "Failed to delete user: "+ ex.getMessage();
		}
	}
	
	@GetMapping("/users/all")
	public Page<UserResponse> listAllUsers(@RequestParam(defaultValue="0") int page)
	{
		Page<User> userPage = adminService.getUsersPaginated(page, 10);
		
		Page<UserResponse> responsePage = userPage.map(u->
		new UserResponse(
				u.getId(),
	            u.getName(),
	            u.getEmail(),
	            u.getContact(),  
	            u.getDepartment().toString(), 
	            u.getDesignation(),
	            u.getRole().toString()));
		
		return responsePage;
	}
}
