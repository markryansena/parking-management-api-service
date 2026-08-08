package com.smartpark.parking_management_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ParkingLotRequestDTO {

    @NotBlank(message = "Parking lot is required.")
    private String parkingLot;

    
}