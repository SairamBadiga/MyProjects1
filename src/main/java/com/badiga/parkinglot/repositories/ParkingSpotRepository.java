package com.badiga.parkinglot.repositories;

import com.badiga.parkinglot.models.ParkingSpot;
import com.badiga.parkinglot.models.ParkingSpotStatus;
import com.badiga.parkinglot.models.ParkingSpotType;
import com.badiga.parkinglot.models.VehicleTypes;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Integer> {
    //Optional<ParkingSpot> generateParkingSpot(VehicleTypes vehicleType);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<ParkingSpot> findFirstByParkingSpotTypeAndParkingSpotStatus(ParkingSpotType parkingSpotType, ParkingSpotStatus parkingSpotStatus);

//    @Query("SELECT * FROM ParkingSpot WHERE ParkingSpotType = :vehicleType AND ParkingSpotStatus = 'Available' LIMIT 1")
//    ParkingSpot findParkingSpot(@Param("vehicleType") VehicleTypes vehicleType);
}
