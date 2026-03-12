package com.mph.employee.DTO;

public class ErrorResponse
{
	private String error;
	private String details;
	
	//constructor with fields
	public ErrorResponse(String error, String details) {
		super();
		this.error = error;
		this.details = details;
	}
	
	//getters and setters
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	
	
}
