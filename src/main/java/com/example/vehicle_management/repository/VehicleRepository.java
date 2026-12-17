
package com.example.vehicle_management.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.vehicle_management.entity.Vehicle;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {

    // Search vehicles by brand
    List<Vehicle> findByBrandIgnoreCase(String brand);

    // Filter vehicles by fuel type
    List<Vehicle> findByFuelTypeIgnoreCase(String fuelType);

    // Find vehicles within a price range
    List<Vehicle> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

}
