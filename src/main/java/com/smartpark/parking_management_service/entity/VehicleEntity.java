package com.smartpark.parking_management_service.entity;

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
@Table (name = "VEHICLE")
@Setter
@Getter
public class VehicleEntity {

	public VehicleEntity() {
		// TODO Auto-generated constructor stub
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "VEHICLE_ID")
	private Long vehicleId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "VEHICLE_TYPE_ID", referencedColumnName = "VEHICLE_TYPE_ID")
	private VehicleTypeEntity vehicle;
	
	@Column(name = "LICENSE_PLATE", nullable=false, length = 20)
	private String licensePlate;
	
	@Column(name = "OWNER_FIRST_NAME", nullable=false, length = 100)
	private String ownerFirstName;
	
	@Column(name = "OWNER_LAST_NAME", nullable=false, length = 100)
	private String ownerLastName;
	
	@Column(name = "LAST_UPDATE", nullable=false)
	private Timestamp lastUpdate;

}
