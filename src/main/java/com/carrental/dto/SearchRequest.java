package com.carrental.dto;

import com.carrental.enums.CarType;
import java.time.LocalDateTime;

public class SearchRequest {
    private CarType carType;
    private String location;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double maxPricePerDay;
    
    // Constructors
    public SearchRequest() {}
    
    public SearchRequest(CarType carType, String location, LocalDateTime startTime, LocalDateTime endTime, double maxPricePerDay) {
        this.carType = carType;
        this.location = location;
        this.startTime = startTime;
        this.endTime = endTime;
        this.maxPricePerDay = maxPricePerDay;
    }
    
    // Getters and Setters
    public CarType getCarType() { return carType; }
    public void setCarType(CarType carType) { this.carType = carType; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public double getMaxPricePerDay() { return maxPricePerDay; }
    public void setMaxPricePerDay(double maxPricePerDay) { this.maxPricePerDay = maxPricePerDay; }
}

// ========== FILE: src/main/java/com/carrental/dto/PaymentRequest.java ==========
