// Line num 27: Here i need return whole parking lot


package com.badiga.parkinglot.services;

import com.badiga.parkinglot.models.Floor;
import com.badiga.parkinglot.models.ParkingSpot;
import com.badiga.parkinglot.models.ParkingSpotStatus;
import com.badiga.parkinglot.models.ParkingSpotType;
import com.badiga.parkinglot.repositories.ParkingSpotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ParkingLotService {
    @Autowired
    private ParkingSpotRepository parkingSpotRepository;
    public void createParkingLot(int num_of_floor, int eachFloor_twoWheeler, int eachFloor_fourWheeler) {
        for (int i = 0; i < num_of_floor; i++) {
            Floor floor = new Floor();
            int twoWheeler = eachFloor_twoWheeler;
            int fourWheeler = eachFloor_fourWheeler;
            while(twoWheeler >0){
                ParkingSpot parkingSpot = new ParkingSpot();
                parkingSpot.setParkingSpotType(ParkingSpotType.TWO_WHEELER);
                parkingSpot.setParkingSpotStatus(ParkingSpotStatus.AVAILABLE);
                parkingSpot.setFloor(floor);
                twoWheeler--;
                parkingSpotRepository.save(parkingSpot);
            }
            while(fourWheeler >0){
                ParkingSpot parkingSpot = new ParkingSpot();
                parkingSpot.setParkingSpotType(ParkingSpotType.TWO_WHEELER);
                parkingSpot.setParkingSpotStatus(ParkingSpotStatus.AVAILABLE);
                parkingSpot.setFloor(floor);
                fourWheeler--;
                parkingSpotRepository.save(parkingSpot);
            }
            twoWheeler = eachFloor_twoWheeler;
            fourWheeler = eachFloor_fourWheeler;

        }


    }
}
