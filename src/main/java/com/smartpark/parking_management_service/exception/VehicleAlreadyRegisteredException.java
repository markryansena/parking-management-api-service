package com.smartpark.parking_management_service.exception;

public class VehicleAlreadyRegisteredException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	  public VehicleAlreadyRegisteredException(String licensePlateNumber) {
	        super("Vehicle with license plate number " + licensePlateNumber + " has been already registered.");
	  }
}
