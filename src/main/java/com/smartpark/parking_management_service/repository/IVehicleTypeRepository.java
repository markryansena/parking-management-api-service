package com.smartpark.parking_management_service.repository;

import org.springframework.data.repository.CrudRepository;

import com.smartpark.parking_management_service.entity.VehicleTypeEntity;

public interface IVehicleTypeRepository extends  CrudRepository <VehicleTypeEntity, Long> {

}
