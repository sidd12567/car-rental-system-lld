package com.carrental.users;

import com.carrental.models.Booking;
import java.util.*;

public class Customer extends User {
    private String licenseNumber;
    private List<Booking> bookingHistory;
    
    public Customer(String userId, String name, String email, String phone, 
                   String address, String licenseNumber) {
        super(userId, name, email, phone, address);
        this.licenseNumber = licenseNumber;
        this.bookingHistory = new ArrayList<>();
    }
    
    public String getLicenseNumber() { return licenseNumber; }
    public List<Booking> getBookingHistory() { return bookingHistory; }
    
    public void addBooking(Booking booking) {
        bookingHistory.add(booking);
    }
}

// ========== FILE: src/main/java/com/carrental/users/Admin.java ==========
