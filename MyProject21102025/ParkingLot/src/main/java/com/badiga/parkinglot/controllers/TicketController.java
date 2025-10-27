package com.badiga.parkinglot.controllers;

import com.badiga.parkinglot.exceptions.ParkingSpotNotAvailable;
import com.badiga.parkinglot.exceptions.VehicleNotFoundException;
import com.badiga.parkinglot.models.Gate;
import com.badiga.parkinglot.models.GateType;
import com.badiga.parkinglot.models.Ticket;
import com.badiga.parkinglot.models.Vehicle;
import com.badiga.parkinglot.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ticket")
public class TicketController {
    @Autowired
    TicketService ticketService;

    @GetMapping("/get/{vehicleNum}/{gateNum}")
    private ResponseEntity<?> issueTicket(@PathVariable String vehicleNum, @PathVariable int gateNum) {
        Gate gate = new Gate();
        gate.setGateNum(gateNum);
        gate.setGate_type(GateType.ENTRY);
        try {
            Ticket ticket = ticketService.issueTicket(vehicleNum, gate);
            return ResponseEntity.ok(ticket);
        }
        catch(VehicleNotFoundException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

        }
        catch(ParkingSpotNotAvailable e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());

        }


    }
    @GetMapping("/getOnline/{vehicleNum}/{gateNum}")
    private ResponseEntity<?> preOnlineBooking(@PathVariable String vehicleNum, @PathVariable int gateNum) {
        Gate gate = new Gate();
        gate.setGateNum(gateNum);
        gate.setGate_type(GateType.ENTRY);
        try {
            Ticket ticket = ticketService.issueTicket(vehicleNum, gate);
            return ResponseEntity.ok(ticket);
        }
        catch(VehicleNotFoundException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());

        }
        catch(ParkingSpotNotAvailable e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());

        }


    }

}
