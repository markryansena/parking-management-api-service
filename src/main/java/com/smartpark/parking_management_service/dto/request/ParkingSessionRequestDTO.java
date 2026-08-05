package com.smartpark.parking_management_service.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingSessionRequestDTO {
	
	@JsonProperty("lot_id")
    private String lotId;

    @JsonProperty("license_plate")
    private String licensePlate;
}
