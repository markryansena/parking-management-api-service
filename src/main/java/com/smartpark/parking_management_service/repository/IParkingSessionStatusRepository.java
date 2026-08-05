package com.smartpark.parking_management_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartpark.parking_management_service.entity.ParkingSessionStatusEntity;

public interface IParkingSessionStatusRepository extends JpaRepository<ParkingSessionStatusEntity, Integer>{
		
}
