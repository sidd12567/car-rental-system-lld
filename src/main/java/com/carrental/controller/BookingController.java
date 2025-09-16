package com.carrental.controller;

import com.carrental.dto.ApiResponse;
import com.carrental.dto.BookingRequest;
import com.carrental.dto.PaymentRequest;
import com.carrental.models.Booking;
import com.carrental.models.Payment;
import com.carrental.services.CarRentalSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    
    @Autowired
    private CarRentalSystem carRentalSystem;
    
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<Booking>> createBooking(@RequestBody BookingRequest bookingRequest) {
        try {
            Booking booking = carRentalSystem.createBooking(
                bookingRequest.getCustomerId(),
                bookingRequest.getCarId(),
                bookingRequest.getStartTime(),
                bookingRequest.getEndTime(),
                bookingRequest.getEstimatedKm()
            );
            
            if (booking != null) {
                return ResponseEntity.ok(ApiResponse.success("Booking created successfully", booking));
            } else {
                return ResponseEntity.badRequest().body(ApiResponse.error("Failed to create booking - car not available or invalid data"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to create booking: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{bookingId}/confirm")
    public ResponseEntity<ApiResponse<String>> confirmBooking(@PathVariable String bookingId, @RequestBody PaymentRequest paymentRequest) {
        try {
            Payment payment = new Payment(
                paymentRequest.getPaymentId(),
                paymentRequest.getBookingId(),
                paymentRequest.getAmount(),
                paymentRequest.getPaymentMethod()
            );
            
            boolean success = carRentalSystem.confirmBooking(bookingId, payment);
            
            if (success) {
                return ResponseEntity.ok(ApiResponse.success("Booking confirmed successfully", bookingId));
            } else {
                return ResponseEntity.badRequest().body(ApiResponse.error("Failed to confirm booking"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to confirm booking: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{bookingId}/start")
    public ResponseEntity<ApiResponse<String>> startRental(@PathVariable String bookingId) {
        try {
            boolean success = carRentalSystem.startRental(bookingId);
            
            if (success) {
                return ResponseEntity.ok(ApiResponse.success("Rental started successfully", bookingId));
            } else {
                return ResponseEntity.badRequest().body(ApiResponse.error("Failed to start rental - booking not confirmed"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to start rental: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{bookingId}/end")
    public ResponseEntity<ApiResponse<String>> endRental(@PathVariable String bookingId, @RequestParam int actualKm) {
        try {
            boolean success = carRentalSystem.endRental(bookingId, actualKm);
            
            if (success) {
                return ResponseEntity.ok(ApiResponse.success("Rental ended successfully", bookingId));
            } else {
                return ResponseEntity.badRequest().body(ApiResponse.error("Failed to end rental - booking not in progress"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to end rental: " + e.getMessage()));
        }
    }
    
    @PostMapping("/{bookingId}/cancel")
    public ResponseEntity<ApiResponse<String>> cancelBooking(@PathVariable String bookingId) {
        try {
            boolean success = carRentalSystem.cancelBooking(bookingId);
            
            if (success) {
                return ResponseEntity.ok(ApiResponse.success("Booking cancelled successfully", bookingId));
            } else {
                return ResponseEntity.badRequest().body(ApiResponse.error("Failed to cancel booking"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to cancel booking: " + e.getMessage()));
        }
    }
    
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<Map<String, Booking>>> getAllBookings() {
        try {
            Map<String, Booking> bookings = carRentalSystem.getAllBookings();
            return ResponseEntity.ok(ApiResponse.success(bookings));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to get bookings: " + e.getMessage()));
        }
    }
}

// ========== FILE: src/main/java/com/carrental/controller/AdminController.java ==========
