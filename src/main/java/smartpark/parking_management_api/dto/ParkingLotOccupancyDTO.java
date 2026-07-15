package smartpark.parking_management_api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParkingLotOccupancyDTO {
	
    @JsonProperty("parking_location")
    private String parkingLocation;

    @JsonProperty("available_parking")
    private Integer availableParking;

    @JsonProperty("status")
    private String status;


}
