package com.example.demo.service;

import com.example.demo.Entity.Vehicle;
import com.example.demo.repository.VehicleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    public List<Vehicle> getAll() {
        return repository.findAll();
    }

    public Vehicle getById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Vehicle not found with id: " + id));
    }

    public Vehicle create(Vehicle vehicle) {
        if (vehicle.getRegistrationNumber() != null &&
                repository.existsByRegistrationNumber(vehicle.getRegistrationNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A vehicle with this registration number already exists");
        }
        return repository.save(vehicle);
    }

    public Vehicle update(Integer id, Vehicle updated) {
        Vehicle existing = getById(id);

        if (updated.getRegistrationNumber() != null &&
                repository.existsByRegistrationNumberAndVehicleIdNot(updated.getRegistrationNumber(), id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Another vehicle already uses this registration number");
        }

        existing.setBrand(updated.getBrand());
        existing.setModel(updated.getModel());
        existing.setVehicleType(updated.getVehicleType());
        existing.setFuelType(updated.getFuelType());
        existing.setManufacturingYear(updated.getManufacturingYear());
        existing.setPrice(updated.getPrice());
        existing.setRegistrationNumber(updated.getRegistrationNumber());
        return repository.save(existing);
    }

    public void delete(Integer id) {
        Vehicle existing = getById(id);
        repository.delete(existing);
    }
}

