package com.smartpark.parking_management_service.dto.response;

import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;

@Getter
@Setter
public class ParkedVehicleDTO {
	private String parkingLocation;
    private String licensePlateNumber;
    private String ownerName;
    private String vehicleType;      
    private Timestamp entryTime;
    
    public ParkedVehicleDTO() {    	
    }
}