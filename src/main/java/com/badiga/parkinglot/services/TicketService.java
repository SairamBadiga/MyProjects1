package com.badiga.parkinglot.services;

import com.badiga.parkinglot.exceptions.ParkingSpotNotAvailable;
import com.badiga.parkinglot.exceptions.VehicleNotFoundException;
import com.badiga.parkinglot.models.*;
import com.badiga.parkinglot.repositories.ParkingSpotRepository;
import com.badiga.parkinglot.repositories.UserRepository;
import com.badiga.parkinglot.repositories.VehicleRepository;
import jakarta.transaction.Transactional;
import jakarta.websocket.RemoteEndpoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TicketService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ParkingSpotRepository parkingSpotRepository;
    @Autowired
    private VehicleRepository vehicleRepository;

    @Transactional
    public synchronized Ticket issueTicket(String vehicleNum, Gate gate) throws VehicleNotFoundException, ParkingSpotNotAvailable {

        Vehicle vehicle = getVehicle(vehicleNum);
        if(vehicle == null) {
            throw new VehicleNotFoundException("The vehicle is not registered, kindly register");
        }
        ParkingSpot parkingSpot = generateParkingSpot(vehicle);
        if(parkingSpot == null) {
            throw new ParkingSpotNotAvailable("All parking spots are filled");
        }
        Ticket ticket = new Ticket();
        User user = getUser(vehicle);
        ticket.setUser(user);
        ticket.setParkingSpot(parkingSpot);
        ticket.setEntryTime(LocalDateTime.now());
        ticket.setGeneratedAt(gate);
        return ticket;

    }
    private Vehicle getVehicle(String vehicleNum) {
        Optional<Vehicle> vehicle = vehicleRepository.findByvehicleNo(vehicleNum);
        return vehicle.orElse(null);

    }
    private User getUser(Vehicle vehicle) {
        //User user = userRepository.findByVehicle(vehicle);
        //return user;
        return null;
    }

    private ParkingSpot generateParkingSpot(Vehicle vehicle) {
        ParkingSpotType type = ParkingSpotType.TWO_WHEELER;
        if(vehicle.getVehicleType() == VehicleTypes.FOUR_WHEELER){
            type = ParkingSpotType.FOUR_WHEELER;
        }

        Optional<ParkingSpot> availableParkingSpot = parkingSpotRepository.findFirstByParkingSpotTypeAndParkingSpotStatus(type, ParkingSpotStatus.AVAILABLE);
        return availableParkingSpot.orElse(null);

    }
}
