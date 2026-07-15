package smartpark.parking_management_api.constant;

import com.fasterxml.jackson.annotation.JsonValue;

public enum ParkingSessionStatus {
	
	PARKED(1),
	PAID_COMPLETED(2);

	private final Integer statusId;
	
	ParkingSessionStatus(Integer statusId) {
	   this.statusId = statusId;
	}

	@JsonValue
	public Integer getStatusId() {
		return statusId;
	}
}
