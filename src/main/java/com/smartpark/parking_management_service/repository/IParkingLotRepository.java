package com.smartpark.parking_management_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartpark.parking_management_service.entity.ParkingLotEntity;


public interface IParkingLotRepository extends JpaRepository<ParkingLotEntity, String>{

}
