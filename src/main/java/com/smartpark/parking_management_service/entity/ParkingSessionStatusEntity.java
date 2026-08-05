package com.smartpark.parking_management_service.entity;

import lombok.Getter;
import lombok.Setter;
import java.sql.Timestamp;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table (name = "PARKING_SESSION_STATUS")
@Setter
@Getter
public class ParkingSessionStatusEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "STATUS_ID")
	private Long statusId;
	
	@Column(name = "STATUS_DESC")
	private String statusDesc;
	
	@Column(name = "LAST_UPDATE", nullable=false)
	private Timestamp lastUpdate;
	
	
	
	
}
