
package com.example.vehicle_management.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.vehicle_management.entity.Vehicle;
import com.example.vehicle_management.service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // Add a vehicle
    @PostMapping
    public ResponseEntity<?> addVehicle(@RequestBody Vehicle vehicle) {

        try {
            Vehicle savedVehicle = vehicleService.saveVehicle(vehicle);
            return new ResponseEntity<>(savedVehicle, HttpStatus.CREATED);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Get all vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    // Search vehicles by brand
    @GetMapping("/search")
    public List<Vehicle> searchByBrand(@RequestParam String brand) {
        return vehicleService.searchByBrand(brand);
    }

    // Filter vehicles by fuel type
    @GetMapping("/filter")
    public List<Vehicle> filterByFuelType(@RequestParam String fuelType) {
        return vehicleService.filterByFuelType(fuelType);
    }

    // Filter vehicles by price range
    @GetMapping("/price-range")
    public ResponseEntity<?> findByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {

        try {
            List<Vehicle> vehicles =
                    vehicleService.findByPriceRange(minPrice, maxPrice);

            return ResponseEntity.ok(vehicles);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Get vehicle by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getVehicleById(@PathVariable Integer id) {

        Vehicle vehicle = vehicleService.getVehicleById(id);

        if (vehicle == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Vehicle not found with ID: " + id));
        }

        return ResponseEntity.ok(vehicle);
    }

    // Update vehicle
    @PutMapping("/{id}")
    public ResponseEntity<?> updateVehicle(
            @PathVariable Integer id,
            @RequestBody Vehicle vehicle) {

        try {
            Vehicle updatedVehicle = vehicleService.updateVehicle(id, vehicle);

            if (updatedVehicle == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Vehicle not found with ID: " + id));
            }

            return ResponseEntity.ok(updatedVehicle);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // Delete vehicle
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicle(@PathVariable Integer id) {

        Vehicle vehicle = vehicleService.getVehicleById(id);

        if (vehicle == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Vehicle not found with ID: " + id));
        }

        vehicleService.deleteVehicle(id);

        return ResponseEntity.noContent().build();
    }
}
