package com.smartpark.parking_management_service.exception;

public class InvalidCredentialsException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	
	  public InvalidCredentialsException() {
	        super("Invalid username or password.");
	  }
}
