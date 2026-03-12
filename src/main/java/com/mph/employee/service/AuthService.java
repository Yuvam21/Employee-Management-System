package com.mph.employee.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mph.employee.DAO.UserRepository;
import com.mph.employee.DTO.AuthRequest;
import com.mph.employee.DTO.AuthResponse;
import com.mph.employee.DTO.RefreshTokenRequest;
import com.mph.employee.exception.TokenRefreshException;
import com.mph.employee.model.User;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mph.employee.DAO.UserRepository;
import com.mph.employee.model.User;


import com.mph.employee.security.JwtTokenUtil;

@Service
public class AuthService
{
//	@Autowired
//	private UserRepository userrepo;
//	
//	public User login(String username, String password)
//	{
//		Optional<User> userOpt = userrepo.findByUsername(username);
//		
//		if(userOpt.isPresent())
//		{
//			User user = userOpt.get();
//			
//			if(user.getPassword().equals(password));
//			return user;
//		}
//		return null;
//	}
	

	

	    private final UserRepository userRepo;
	    private final JwtTokenUtil jwtTokenUtil;
	    private final PasswordEncoder passwordEncoder;
	    private final AuthenticationManager authenticationManager;

	    @Value("${jwt.expiration}")
	    private Long jwtExpiration;

	    @Value("${jwt.refreshToken.expiration}")
	    private Long refreshExpiration;

	    public AuthService(UserRepository userRepo,
	                       JwtTokenUtil jwtTokenUtil,
	                       PasswordEncoder passwordEncoder,
	                       AuthenticationManager authenticationManager) {
	        this.userRepo = userRepo;
	        this.jwtTokenUtil = jwtTokenUtil;
	        this.passwordEncoder = passwordEncoder;
	        this.authenticationManager = authenticationManager;
	    }

	    public AuthResponse login(AuthRequest request) {
	        Authentication authentication = authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
	        );

	        SecurityContextHolder.getContext().setAuthentication(authentication);
//	        User user = (User) authentication.getPrincipal();
	        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

	        String accessToken = jwtTokenUtil.generateToken((UserDetails) userDetails);
	        String refreshToken = jwtTokenUtil.generateRefreshToken((UserDetails) userDetails);
	        
	        User user = userRepo.findByUsername(userDetails.getUsername())
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        return AuthResponse.fromUserAndTokens(user, accessToken, refreshToken, jwtExpiration);
	    }

	    
	    public AuthResponse refreshToken(RefreshTokenRequest request) {
	        String refreshToken = request.getRefreshToken();
	        String username = jwtTokenUtil.extractUsername(refreshToken);

	        if (username == null) {
	            throw new TokenRefreshException("Invalid refresh token");
	        }

	        User user = userRepo.findByUsername(username)
	                .orElseThrow(() -> new TokenRefreshException("User not found"));

	        if (!jwtTokenUtil.validateToken(refreshToken, (UserDetails) user)) {
	            throw new TokenRefreshException("Invalid refresh token");
	        }

	        String newAccessToken = jwtTokenUtil.generateToken((UserDetails) user);

	        return AuthResponse.fromUserAndTokens(user, newAccessToken, refreshToken, jwtExpiration);
	    }

	    
	    public User getCurrentUser() {
	        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	        if (authentication == null || !authentication.isAuthenticated() ||
	                "anonymousUser".equals(authentication.getPrincipal())) {
	            return null;
	        }
	        return (User) authentication.getPrincipal();
	}

	
	
	
}
