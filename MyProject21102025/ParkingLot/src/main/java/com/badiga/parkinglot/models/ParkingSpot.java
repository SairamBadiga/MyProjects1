package com.badiga.parkinglot.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class ParkingSpot extends BaseModel {
    @Enumerated(EnumType.STRING)
    private ParkingSpotType parkingSpotType;
    @Enumerated(EnumType.STRING)
    private ParkingSpotStatus parkingSpotStatus;
    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "floor_id")
    private Floor floor;


    //Setters and Getters


    public ParkingSpotType getParkingSpotType() {
        return parkingSpotType;
    }

    public void setParkingSpotType(ParkingSpotType parkingSpotType) {
        this.parkingSpotType = parkingSpotType;
    }

    public ParkingSpotStatus getParkingSpotStatus() {
        return parkingSpotStatus;
    }

    public void setParkingSpotStatus(ParkingSpotStatus parkingSpotStatus) {
        this.parkingSpotStatus = parkingSpotStatus;
    }

    public Floor getFloor() {
        return floor;
    }

    public void setFloor(Floor floor) {
        this.floor = floor;
    }
}
