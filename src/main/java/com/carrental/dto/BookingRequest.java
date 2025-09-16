package com.carrental.dto;

import java.time.LocalDateTime;

public class BookingRequest {
    private String customerId;
    private String carId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int estimatedKm;
    
    // Constructors
    public BookingRequest() {}
    
    public BookingRequest(String customerId, String carId, LocalDateTime startTime, LocalDateTime endTime, int estimatedKm) {
        this.customerId = customerId;
        this.carId = carId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.estimatedKm = estimatedKm;
    }
    
    // Getters and Setters
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public String getCarId() { return carId; }
    public void setCarId(String carId) { this.carId = carId; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public int getEstimatedKm() { return estimatedKm; }
    public void setEstimatedKm(int estimatedKm) { this.estimatedKm = estimatedKm; }
}

// ========== FILE: src/main/java/com/carrental/dto/SearchRequest.java ==========
