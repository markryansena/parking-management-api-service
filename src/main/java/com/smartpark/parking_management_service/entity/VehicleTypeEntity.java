package com.smartpark.parking_management_service.entity;

import java.sql.Timestamp;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleTypeEntity {

	public VehicleTypeEntity() {
		// TODO Auto-generated constructor stub
	}
	
	private Long vehicleTypeId;
	
	private String vehicleTypeDescription;	
	
	private Timestamp lastUpdate;
	

}
