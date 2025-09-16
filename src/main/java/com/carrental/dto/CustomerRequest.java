package com.carrental.dto;

public class CustomerRequest {
    private String userId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String licenseNumber;
    
    // Constructors
    public CustomerRequest() {}
    
    public CustomerRequest(String userId, String name, String email, String phone, String address, String licenseNumber) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.licenseNumber = licenseNumber;
    }
    
    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
}

// ========== FILE: src/main/java/com/carrental/dto/BookingRequest.java ==========
