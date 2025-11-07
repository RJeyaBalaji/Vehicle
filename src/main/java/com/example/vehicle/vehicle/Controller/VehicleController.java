package com.example.vehicle.vehicle.Controller;

import com.example.vehicle.vehicle.Model.Vehicle;
import com.example.vehicle.vehicle.Service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping("/add-vehicle")
    public Vehicle addVehicle(@RequestBody Vehicle vehicle){
        return vehicleService.createVehicle(vehicle);
    }

    @GetMapping("/view-vehicle")
    public List<Vehicle> viewVehicle(){
        return vehicleService.viewVehicle();
    }

}
