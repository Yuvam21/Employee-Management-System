package com.mph.employee.restController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mph.employee.DTO.AuthRequest;
import com.mph.employee.DTO.AuthResponse;
import com.mph.employee.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class RestAuthController
{
	@Autowired
	private AuthService authService;
	
	@PostMapping("/login")
	public AuthResponse login(@RequestBody AuthRequest request)
	{
		return authService.login(request);
	}
}
