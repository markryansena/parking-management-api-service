package com.smartpark.parking_management_service.repository;


import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.smartpark.parking_management_service.entity.VehicleEntity;
import com.smartpark.parking_management_service.entity.ParkingSessionEntity;

public interface IParkingSessionRepository extends JpaRepository <ParkingSessionEntity, Integer>{
		
	boolean existsByVehicleAndExitTimeIsNull(VehicleEntity vehicle);
	
	Optional<ParkingSessionEntity> findByVehicleAndExitTimeIsNull(VehicleEntity vehicle);
	
	List<ParkingSessionEntity> findByParkingLot_LotIdAndExitTimeIsNull(String lotId);
	
}
