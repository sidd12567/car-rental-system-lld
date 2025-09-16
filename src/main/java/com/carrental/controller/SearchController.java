package com.carrental.controller;

import com.carrental.dto.ApiResponse;
import com.carrental.dto.SearchRequest;
import com.carrental.models.Car;
import com.carrental.models.SearchCriteria;
import com.carrental.services.CarRentalSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "*")
public class SearchController {
    
    @Autowired
    private CarRentalSystem carRentalSystem;
    
    @PostMapping("/cars")
    public ResponseEntity<ApiResponse<List<Car>>> searchCars(@RequestBody SearchRequest searchRequest) {
        try {
            SearchCriteria criteria = new SearchCriteria(
                searchRequest.getCarType(),
                searchRequest.getLocation(),
                searchRequest.getStartTime(),
                searchRequest.getEndTime(),
                searchRequest.getMaxPricePerDay()
            );
            
            List<Car> availableCars = carRentalSystem.searchCars(criteria);
            return ResponseEntity.ok(ApiResponse.success("Found " + availableCars.size() + " available cars", availableCars));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to search cars: " + e.getMessage()));
        }
    }
}

// ========== FILE: src/main/java/com/carrental/controller/BookingController.java ==========
