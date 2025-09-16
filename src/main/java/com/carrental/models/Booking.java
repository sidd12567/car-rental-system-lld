package com.carrental.models;

import com.carrental.users.Customer;
import com.carrental.enums.BookingStatus;
import java.time.LocalDateTime;

public class Booking {
    private String bookingId;
    private Customer customer;
    private Car car;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime actualStartTime;
    private LocalDateTime actualEndTime;
    private int estimatedKm;
    private int actualKm;
    private BookingStatus status;
    private double totalAmount;
    private Payment payment;
    
    public Booking(String bookingId, Customer customer, Car car, 
                  LocalDateTime startTime, LocalDateTime endTime, int estimatedKm) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.car = car;
        this.startTime = startTime;
        this.endTime = endTime;
        this.estimatedKm = estimatedKm;
        this.status = BookingStatus.PENDING;
    }
    
    public String getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Car getCar() { return car; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public LocalDateTime getActualStartTime() { return actualStartTime; }
    public void setActualStartTime(LocalDateTime actualStartTime) { 
        this.actualStartTime = actualStartTime; 
    }
    public LocalDateTime getActualEndTime() { return actualEndTime; }
    public void setActualEndTime(LocalDateTime actualEndTime) { 
        this.actualEndTime = actualEndTime; 
    }
    public int getEstimatedKm() { return estimatedKm; }
    public int getActualKm() { return actualKm; }
    public void setActualKm(int actualKm) { this.actualKm = actualKm; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
}

// ========== FILE: src/main/java/com/carrental/models/SearchCriteria.java ==========
