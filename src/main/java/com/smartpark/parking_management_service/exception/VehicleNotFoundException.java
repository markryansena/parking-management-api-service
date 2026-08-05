package com.smartpark.parking_management_service.exception;

public class VehicleNotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	  public VehicleNotFoundException(String licensePlateNumber) {
	        super("Vehicle with license plate number " + licensePlateNumber + " not found.");
	  }
}
