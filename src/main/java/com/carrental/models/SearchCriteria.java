package com.carrental.models;

import com.carrental.enums.CarType;
import java.time.LocalDateTime;

public class SearchCriteria {
    private CarType carType;
    private String location;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double maxPricePerDay;
    
    public SearchCriteria(CarType carType, String location, LocalDateTime startTime, 
                         LocalDateTime endTime, double maxPricePerDay) {
        this.carType = carType;
        this.location = location;
        this.startTime = startTime;
        this.endTime = endTime;
        this.maxPricePerDay = maxPricePerDay;
    }
    
    public CarType getCarType() { return carType; }
    public String getLocation() { return location; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public double getMaxPricePerDay() { return maxPricePerDay; }
}

// ========== FILE: src/main/java/com/carrental/services/PricingStrategy.java ==========
