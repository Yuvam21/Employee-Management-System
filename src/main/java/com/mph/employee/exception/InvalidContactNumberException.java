package com.mph.employee.exception;

public class InvalidContactNumberException extends RuntimeException 
{
	public InvalidContactNumberException(String message)
	{
		super(message);
	}
}
