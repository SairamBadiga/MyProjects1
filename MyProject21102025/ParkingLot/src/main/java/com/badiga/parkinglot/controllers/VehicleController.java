package com.badiga.parkinglot.controllers;

import com.badiga.parkinglot.dtos.VehicleRegisterDto;
import com.badiga.parkinglot.models.Vehicle;
import com.badiga.parkinglot.services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {
    @Autowired
    private VehicleService vehicleService;
    @PostMapping("/register")
    public Vehicle registerVehicle(@RequestBody VehicleRegisterDto vehicleRegisterDto) {
        return vehicleService.registerVehicle(vehicleRegisterDto.getVehicleNum(), vehicleRegisterDto.getVehicleType(), vehicleRegisterDto.getUserName(), vehicleRegisterDto.getEmail(), vehicleRegisterDto.getPassword(), vehicleRegisterDto.getAddress(), vehicleRegisterDto.getAge(), vehicleRegisterDto.getPhoneNum());



    }

}
