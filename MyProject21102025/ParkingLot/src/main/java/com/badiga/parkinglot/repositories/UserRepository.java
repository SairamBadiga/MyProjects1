package com.badiga.parkinglot.repositories;

import com.badiga.parkinglot.models.User;
import com.badiga.parkinglot.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByName(String name);
    //User findByVehicle(Vehicle vehicle);
    //User addUser(User user);
}
