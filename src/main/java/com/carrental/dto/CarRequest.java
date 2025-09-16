package com.carrental.dto;

import com.carrental.enums.CarType;

public class CarRequest {
    private String carId;
    private String make;
    private String model;
    private int year;
    private String licensePlate;
    private CarType carType;
    private double pricePerDay;
    private double pricePerKm;
    private String location;
    private int maxKmPerDay;
    
    // Constructors
    public CarRequest() {}
    
    public CarRequest(String carId, String make, String model, int year, String licensePlate,
                     CarType carType, double pricePerDay, double pricePerKm, String location, int maxKmPerDay) {
        this.carId = carId;
        this.make = make;
        this.model = model;
        this.year = year;
        this.licensePlate = licensePlate;
        this.carType = carType;
        this.pricePerDay = pricePerDay;
        this.pricePerKm = pricePerKm;
        this.location = location;
        this.maxKmPerDay = maxKmPerDay;
    }
    
    // Getters and Setters
    public String getCarId() { return carId; }
    public void setCarId(String carId) { this.carId = carId; }
    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
    public CarType getCarType() { return carType; }
    public void setCarType(CarType carType) { this.carType = carType; }
    public double getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }
    public double getPricePerKm() { return pricePerKm; }
    public void setPricePerKm(double pricePerKm) { this.pricePerKm = pricePerKm; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public int getMaxKmPerDay() { return maxKmPerDay; }
    public void setMaxKmPerDay(int maxKmPerDay) { this.maxKmPerDay = maxKmPerDay; }
}

// ========== FILE: src/main/java/com/carrental/dto/CustomerRequest.java ==========
