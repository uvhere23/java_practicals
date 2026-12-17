
package com.example.vehicle_management.service;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.vehicle_management.entity.Vehicle;
import com.example.vehicle_management.repository.VehicleRepository;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Validate manufacturing year
    private void validateManufacturingYear(Vehicle vehicle) {

        if (vehicle.getManufacturingYear() != null &&
                vehicle.getManufacturingYear() > Year.now().getValue()) {

            throw new IllegalArgumentException(
                    "Manufacturing year cannot be in the future. Current year is "
                    + Year.now().getValue());
        }
    }

    // Add a vehicle
    public Vehicle saveVehicle(Vehicle vehicle) {
        validateManufacturingYear(vehicle);
        return vehicleRepository.save(vehicle);
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Get vehicle by ID
    public Vehicle getVehicleById(Integer id) {
        return vehicleRepository.findById(id).orElse(null);
    }

    // Delete vehicle
    public void deleteVehicle(Integer id) {
        vehicleRepository.deleteById(id);
    }

    // Update vehicle
    public Vehicle updateVehicle(Integer id, Vehicle updatedVehicle) {

        Vehicle existingVehicle = vehicleRepository.findById(id).orElse(null);

        if (existingVehicle == null) {
            return null;
        }

        validateManufacturingYear(updatedVehicle);

        existingVehicle.setBrand(updatedVehicle.getBrand());
        existingVehicle.setModel(updatedVehicle.getModel());
        existingVehicle.setVehicleType(updatedVehicle.getVehicleType());
        existingVehicle.setFuelType(updatedVehicle.getFuelType());
        existingVehicle.setManufacturingYear(updatedVehicle.getManufacturingYear());
        existingVehicle.setPrice(updatedVehicle.getPrice());
        existingVehicle.setRegistrationNumber(updatedVehicle.getRegistrationNumber());

        return vehicleRepository.save(existingVehicle);
    }

    // Search vehicles by brand
    public List<Vehicle> searchByBrand(String brand) {
        return vehicleRepository.findByBrandIgnoreCase(brand);
    }

    // Filter vehicles by fuel type
    public List<Vehicle> filterByFuelType(String fuelType) {
        return vehicleRepository.findByFuelTypeIgnoreCase(fuelType);
    }

    // Find vehicles within a price range
    public List<Vehicle> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {

        if (minPrice.compareTo(maxPrice) > 0) {
            throw new IllegalArgumentException(
                    "Minimum price cannot be greater than maximum price.");
        }

        return vehicleRepository.findByPriceBetween(minPrice, maxPrice);
    }
}
