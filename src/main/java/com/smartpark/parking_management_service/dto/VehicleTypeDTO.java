package com.smartpark.parking_management_service.dto;

import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;

@Getter
@Setter
public class VehicleTypeDTO {		
		
	private Long vehicleTypeId;	
	
	private String vehicleType;	

	private Timestamp lastUpdate;
	
	public VehicleTypeDTO() {
		// TODO Auto-generated constructor stub
	}
	
	

}
