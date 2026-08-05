package com.smartpark.parking_management_service.dto.response;

import java.math.BigDecimal;
import java.sql.Timestamp;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingSessionResponseDTO {
	
	@JsonProperty("parking_session_id")
	private Long parkingSessionId;	
	
	@JsonProperty("parking_location")
	private String parkingLocation;	
	
	@JsonProperty("license_plate")
	private String licensePlateNumber;	
	
	@JsonProperty("entry_time")
	private Timestamp entryTime;	
	
	@JsonProperty("exit_time")
	private Timestamp exitTime;	
	
	@JsonProperty("total_minutes")
	private BigDecimal totalMinutes;	
	
	@JsonProperty("total_cost") 
	private BigDecimal totalCost;	
	
	@JsonProperty("status")
	private String status;	
	
	public ParkingSessionResponseDTO() {}

}
