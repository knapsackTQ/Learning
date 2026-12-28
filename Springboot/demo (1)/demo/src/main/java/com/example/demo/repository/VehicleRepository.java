package com.example.demo.repository;

import com.example.demo.Entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
    boolean existsByRegistrationNumber(String registrationNumber);
    boolean existsByRegistrationNumberAndVehicleIdNot(String registrationNumber, Integer vehicleId);
}
