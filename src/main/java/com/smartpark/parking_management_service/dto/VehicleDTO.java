package com.smartpark.parking_management_service.dto;

import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;

@Getter
@Setter
public class VehicleDTO {
	
	private Long vehicleId;		
		
	private Integer vehicleTypeId;		
		
	private String licensePlate;		
		
	private String ownerFirstName;		
		
	private String ownerLastName;		
		
	private Timestamp lastUpdate;	
	
	public VehicleDTO() {
		// TODO Auto-generated constructor stub
	}
	
	

}
