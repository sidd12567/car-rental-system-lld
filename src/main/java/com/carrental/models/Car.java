package com.carrental.models;

import com.carrental.enums.CarType;
import com.carrental.enums.CarStatus;

public class Car {
    private String carId;
    private String make;
    private String model;
    private int year;
    private String licensePlate;
    private CarType carType;
    private CarStatus status;
    private double pricePerDay;
    private double pricePerKm;
    private String location;
    private int maxKmPerDay;
    
    public Car(String carId, String make, String model, int year, String licensePlate,
              CarType carType, double pricePerDay, double pricePerKm, 
              String location, int maxKmPerDay) {
        this.carId = carId;
        this.make = make;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
        this.carType = carType;
        this.status = CarStatus.AVAILABLE;
        this.pricePerDay = pricePerDay;
        this.pricePerKm = pricePerKm;
        this.location = location;
        this.maxKmPerDay = maxKmPerDay;
    }
    
    public String getCarId() { return carId; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getLicensePlate() { return licensePlate; }
    public CarType getCarType() { return carType; }
    public CarStatus getStatus() { return status; }
    public void setStatus(CarStatus status) { this.status = status; }
    public double getPricePerDay() { return pricePerDay; }
    public double getPricePerKm() { return pricePerKm; }
    public String getLocation() { return location; }
    public int getMaxKmPerDay() { return maxKmPerDay; }
    
    public boolean isAvailable() {
        return status == CarStatus.AVAILABLE;
    }
}

// ========== FILE: src/main/java/com/carrental/models/Payment.java ==========
