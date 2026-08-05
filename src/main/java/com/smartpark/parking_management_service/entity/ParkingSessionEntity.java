package com.smartpark.parking_management_service.entity;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table (name = "PARKING_SESSION")
@Setter
@Getter
public class ParkingSessionEntity {
	
	public ParkingSessionEntity() {
		
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PARKING_SESSION_ID")
	private Long parkingSessionId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "LOT_ID")
	private ParkingLotEntity parkingLot;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "VEHICLE_ID", nullable=false)
	private VehicleEntity vehicle;
		
	@Column(name = "ENTRY_TIME", nullable=false)
	private Timestamp entryTime;
	
	@Column(name = "EXIT_TIME")
	private Timestamp exitTime;
	
	@Column(name = "TOTAL_MINUTES", precision = 10, scale = 2)
	private BigDecimal totalMinutes;
	
	@Column(name = "TOTAL_COST", precision = 10, scale = 2)
	private BigDecimal totalCost;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "STATUS_ID")
	private ParkingSessionStatusEntity parkingSessionStatus;
	
	
	

}
