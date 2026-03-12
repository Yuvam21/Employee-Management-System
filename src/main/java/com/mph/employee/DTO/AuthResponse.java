package com.mph.employee.DTO;

import java.time.LocalDateTime;

import com.mph.employee.model.User;

public class AuthResponse 
{
	private String accessToken;
	private String refreshToken;
	private String tokenType="Bearer";
	private Long userId;
	private String username;
	private String role;
	private LocalDateTime expiresAt;
	



	//no-args constructor
	public AuthResponse() {
		super();
	}
	
	//args-constructor
	public AuthResponse(String accessToken, String refreshToken, String tokenType, Long userId, String username,String role,
			LocalDateTime expiresAt) {
		super();
		this.accessToken = accessToken;
		this.refreshToken = refreshToken;
		this.tokenType = tokenType;
		this.userId = userId;
		this.username = username;
		this.role=role;
		this.expiresAt = expiresAt;
	}
	
	//getters and setters
	public String getAccessToken() {
		return accessToken;
	}
	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}
	public String getRefreshToken() {
		return refreshToken;
	}
	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}
	public String getTokenType() {
		return tokenType;
	}
	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public LocalDateTime getExpiresAt() {
		return expiresAt;
	}
	public void setExpiresAt(LocalDateTime expiresAt) {
		this.expiresAt = expiresAt;
	}
	
	
	 public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	 public static AuthResponse fromUserAndTokens(User user, String accessToken, String refreshToken, long expirationMs) {
	        AuthResponse response = new AuthResponse();
	        response.setAccessToken(accessToken);
	        response.setRefreshToken(refreshToken);
	        response.setTokenType("Bearer");
	        response.setUserId(user.getId());
	        response.setUsername(user.getUsername());
	        response.setRole(user.getRole().name());
	        response.setExpiresAt(LocalDateTime.now().plusSeconds(expirationMs / 1000));
	        return response;
	    }
}
