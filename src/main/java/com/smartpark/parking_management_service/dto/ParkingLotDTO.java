package com.smartpark.parking_management_service.dto;

import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;
import java.math.BigDecimal;

@Getter
@Setter
public class ParkingLotDTO {
	
	private String lotId;	

	private String location;	
	
	private Integer capacity;
	
	private Integer occupiedSpaces;	
	
	private BigDecimal costPerMinute;	
	
	private Timestamp lastUpdate;
	
	public ParkingLotDTO() {}
}
