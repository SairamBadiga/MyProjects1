package com.badiga.parkinglot.services;

import com.badiga.parkinglot.models.User;
import com.badiga.parkinglot.models.Vehicle;
import com.badiga.parkinglot.models.VehicleTypes;
import com.badiga.parkinglot.repositories.UserRepository;
import com.badiga.parkinglot.repositories.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VehicleService {
    @Autowired
    private VehicleRepository vehicleRepository;
    public Vehicle registerVehicle(String vehicleNum, VehicleTypes vehicleType, String userName, String email, String password, String address, int age, long phoneNum) {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleType(vehicleType);
        vehicle.setVehicleNo(vehicleNum);
        User user = new User();
        user.setName(userName);
        user.setEmail(email);
        user.setPassword(password);
        user.setAddress(address);
        user.setAge(age);
        user.setPhone(phoneNum);
        vehicle.setUser(user);
        vehicleRepository.save(vehicle);
        return vehicle;


    }

}
