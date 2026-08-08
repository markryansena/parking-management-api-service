package com.smartpark.parking_management_service.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "VEHICLE_TYPE")
public class VehicleTypeEntity {

	public VehicleTypeEntity() {		
	}
	
	@Id
	@Column(name = "VEHICLE_TYPE_ID")
	private Long vehicleTypeId;
	
	@Column(name = "VEHICLE_TYPE")
	private String vehicleType;	
	
	 @Column(name = "LAST_UPDATE")
	private Timestamp lastUpdate;
	

}
