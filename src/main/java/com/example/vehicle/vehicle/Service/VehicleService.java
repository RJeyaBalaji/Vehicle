package com.example.vehicle.vehicle.Service;

import com.example.vehicle.vehicle.Model.Vehicle;
import com.example.vehicle.vehicle.Repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public Vehicle createVehicle(Vehicle vehicle){
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> viewVehicle(){
        return vehicleRepository.findAll();
    }
}
