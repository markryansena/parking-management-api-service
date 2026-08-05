package com.smartpark.parking_management_service.constant;

import com.fasterxml.jackson.annotation.JsonValue;

public enum ParkingLotStatus {
	AVAILABLE("AVAILABLE"),
	FULL_PARKING("FULL PARKING"),
	CLOSED("CLOSED"),
	UNDER_MAINTENANCE("UNDER MAINTENANCE"),
	RESERVED("RESERVED PARKING");

	private final String value;
	
	ParkingLotStatus(String value) {
	   this.value = value;
	}

	@JsonValue
	public String getValue() {
		return value;
	}
}
