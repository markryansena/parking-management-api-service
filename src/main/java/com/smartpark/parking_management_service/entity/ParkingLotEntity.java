package com.smartpark.parking_management_service.entity;

import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;
import java.math.BigDecimal;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
@Table (name = "PARKING_LOT")
@Setter
@Getter
public class ParkingLotEntity {
	public ParkingLotEntity() {}
	
	@Id	
	@Column(name = "LOT_ID")
	private String lotId;
	
	@Column(name = "LOCATION", nullable=false, length = 256)
	private String location;
	
	@Column(name = "CAPACITY", nullable=false)
	private Integer capacity;
	
	@Column(name = "OCCUPIED_SPACES")
	private Integer occupiedSpaces;
	
	@Column(name = "COST_PER_MINUTE")
	private BigDecimal costPerMinute;
	
	@Column(name = "LAST_UPDATE", nullable=false)
	private Timestamp lastUpdate;
	
	
}
