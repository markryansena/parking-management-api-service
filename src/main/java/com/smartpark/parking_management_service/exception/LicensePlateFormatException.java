package com.smartpark.parking_management_service.exception;

public class LicensePlateFormatException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	  public LicensePlateFormatException(String licensePlateNumber) {
	        super("License plate number " + licensePlateNumber + " is in invalid format.");
	  }
}
