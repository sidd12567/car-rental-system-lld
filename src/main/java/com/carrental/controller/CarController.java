package com.carrental.controller;

import com.carrental.dto.ApiResponse;
import com.carrental.dto.CarRequest;
import com.carrental.models.Car;
import com.carrental.services.CarRentalSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cars")
@CrossOrigin(origins = "*")
public class CarController {
    
    @Autowired
    private CarRentalSystem carRentalSystem;
    
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<String>> addCar(@RequestBody CarRequest carRequest) {
        try {
            Car car = new Car(
                carRequest.getCarId(),
                carRequest.getMake(),
                carRequest.getModel(),
                carRequest.getYear(),
                carRequest.getLicensePlate(),
                carRequest.getCarType(),
                carRequest.getPricePerDay(),
                carRequest.getPricePerKm(),
                carRequest.getLocation(),
                carRequest.getMaxKmPerDay()
            );
            
            carRentalSystem.addCar(car);
            return ResponseEntity.ok(ApiResponse.success("Car added successfully", carRequest.getCarId()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to add car: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{carId}")
    public ResponseEntity<ApiResponse<Car>> getCar(@PathVariable String carId) {
        try {
            Car car = carRentalSystem.getCar(carId);
            if (car != null) {
                return ResponseEntity.ok(ApiResponse.success(car));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to get car: " + e.getMessage()));
        }
    }
    
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<Map<String, Car>>> getAllCars() {
        try {
            Map<String, Car> cars = carRentalSystem.getAllCars();
            return ResponseEntity.ok(ApiResponse.success(cars));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to get cars: " + e.getMessage()));
        }
    }
    
    @DeleteMapping("/{carId}")
    public ResponseEntity<ApiResponse<String>> removeCar(@PathVariable String carId) {
        try {
            carRentalSystem.removeCar(carId);
            return ResponseEntity.ok(ApiResponse.success("Car removed successfully", carId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to remove car: " + e.getMessage()));
        }
    }
}

// ========== FILE: src/main/java/com/carrental/controller/CustomerController.java ==========
