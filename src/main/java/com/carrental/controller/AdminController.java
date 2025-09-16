package com.carrental.controller;

import com.carrental.dto.ApiResponse;
import com.carrental.enums.CarStatus;
import com.carrental.models.Booking;
import com.carrental.models.Car;
import com.carrental.services.CarRentalSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    
    @Autowired
    private CarRentalSystem carRentalSystem;
    
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboard() {
        try {
            Map<String, Car> cars = carRentalSystem.getAllCars();
            Map<String, Booking> bookings = carRentalSystem.getAllBookings();
            
            // Create dashboard data
            Map<String, Object> dashboardData = Map.of(
                "totalCars", cars.size(),
                "totalBookings", bookings.size(),
                "availableCars", cars.values().stream().mapToInt(car -> car.isAvailable() ? 1 : 0).sum(),
                "cars", cars,
                "bookings", bookings
            );
            
            return ResponseEntity.ok(ApiResponse.success(dashboardData));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to get dashboard data: " + e.getMessage()));
        }
    }
    
    @PostMapping("/cars/{carId}/maintenance")
    public ResponseEntity<ApiResponse<String>> setCarMaintenance(@PathVariable String carId) {
        try {
            Car car = carRentalSystem.getCar(carId);
            if (car != null) {
                car.setStatus(CarStatus.MAINTENANCE);
                return ResponseEntity.ok(ApiResponse.success("Car set to maintenance mode", carId));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to set car maintenance: " + e.getMessage()));
        }
    }
    
    @PostMapping("/cars/{carId}/available")
    public ResponseEntity<ApiResponse<String>> setCarAvailable(@PathVariable String carId) {
        try {
            Car car = carRentalSystem.getCar(carId);
            if (car != null) {
                car.setStatus(CarStatus.AVAILABLE);
                return ResponseEntity.ok(ApiResponse.success("Car set to available", carId));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to set car available: " + e.getMessage()));
        }
    }
}