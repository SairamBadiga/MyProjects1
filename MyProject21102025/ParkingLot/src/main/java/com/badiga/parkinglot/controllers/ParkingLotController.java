package com.badiga.parkinglot.controllers;

import com.badiga.parkinglot.services.ParkingLotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parkingLot")
public class ParkingLotController {
    @Autowired
    private ParkingLotService parkingLotService;
    @PostMapping("post/{num_of_floor}/{eachFloor_twoWheeler}/{eachFloor_fourWheeler}")
    public String createParkingLot(@PathVariable int num_of_floor, @PathVariable int eachFloor_twoWheeler, @PathVariable int eachFloor_fourWheeler) {
        parkingLotService.createParkingLot(num_of_floor, eachFloor_twoWheeler, eachFloor_fourWheeler);
        return "Success";

    }
}
