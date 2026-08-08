package com.smartpark.parking_management_service.exception;

public class VehicleTypeNotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	  public VehicleTypeNotFoundException(long vehicleTypeId) {
	        super("Vehicle Type Id " + vehicleTypeId + " not found.");
	  }
}
