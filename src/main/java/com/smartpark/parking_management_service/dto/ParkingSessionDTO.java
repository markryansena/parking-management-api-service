package com.smartpark.parking_management_service.dto;

import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;
import java.math.BigDecimal;

@Getter
@Setter
public class ParkingSessionDTO {
	
	public ParkingSessionDTO() {
		
	}	
	
	private Long parkingSessionId;
	
	private Long lotId;	
	
	private Long vehicleId;
		
	private Timestamp entryTime;
	
	private Timestamp exitTime;
	
	private BigDecimal totalMinutes;
	
	private BigDecimal totalCost;
	
	private Long statusId;

}
