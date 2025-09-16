package com.carrental.controller;

import com.carrental.dto.ApiResponse;
import com.carrental.dto.CustomerRequest;
import com.carrental.models.Booking;
import com.carrental.users.Customer;
import com.carrental.services.CarRentalSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {
    
    @Autowired
    private CarRentalSystem carRentalSystem;
    
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> registerCustomer(@RequestBody CustomerRequest customerRequest) {
        try {
            Customer customer = new Customer(
                customerRequest.getUserId(),
                customerRequest.getName(),
                customerRequest.getEmail(),
                customerRequest.getPhone(),
                customerRequest.getAddress(),
                customerRequest.getLicenseNumber()
            );
            
            carRentalSystem.addCustomer(customer);
            return ResponseEntity.ok(ApiResponse.success("Customer registered successfully", customerRequest.getUserId()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to register customer: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{customerId}")
    public ResponseEntity<ApiResponse<Customer>> getCustomer(@PathVariable String customerId) {
        try {
            Customer customer = carRentalSystem.getCustomer(customerId);
            if (customer != null) {
                return ResponseEntity.ok(ApiResponse.success(customer));
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to get customer: " + e.getMessage()));
        }
    }
    
    @GetMapping("/{customerId}/bookings")
    public ResponseEntity<ApiResponse<List<Booking>>> getCustomerBookings(@PathVariable String customerId) {
        try {
            List<Booking> bookings = carRentalSystem.getBookingsByCustomer(customerId);
            return ResponseEntity.ok(ApiResponse.success(bookings));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to get customer bookings: " + e.getMessage()));
        }
    }
}

// ========== FILE: src/main/java/com/carrental/controller/SearchController.java ==========
