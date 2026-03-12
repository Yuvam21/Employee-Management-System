package com.mph.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mph.employee.DTO.AuthRequest;
import com.mph.employee.DTO.AuthResponse;
import com.mph.employee.model.Role;
import com.mph.employee.model.User;
import com.mph.employee.service.AuthService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController
{
	@Autowired
	private AuthService authService;
	
	@GetMapping("/login") 
	public String showLoginPage() 
	{ 
		return "login"; 
	}
	
//	@PostMapping("/login")
//	public String processLogin(@RequestParam String username,@RequestParam String password, HttpSession session,Model model)
//	{
//		User user = authService.login(username, password);
//		if(user==null)
//		{
//			model.addAttribute("error", "Invalid username or password");
//			return "login";
//		}
//		
//		session.setAttribute("loggedInUser", user);
//		
//		if(user.getRole()==Role.Admin)
//		{
//			return "redirect:/admin";
//		}
//		else
//		{
//			return "redirect:/employee";
//		}
//	}
	
	@PostMapping("/login")
    public String processLogin(AuthRequest request, Model model, HttpServletResponse response) 
	{
        try {
            AuthResponse authResponse = authService.login(request);

            
            Cookie jwtCookie = new Cookie("JWT_TOKEN", authResponse.getAccessToken());
            jwtCookie.setHttpOnly(true);   
            jwtCookie.setSecure(false);    
            jwtCookie.setPath("/");
            response.addCookie(jwtCookie);

            
            if ("ADMIN".equalsIgnoreCase(authResponse.getRole())) {
                return "redirect:/admin";
            } else {
                return "redirect:/employee";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }
}
