package com.carrental.users;

public class Admin extends User {
    private String adminLevel;
    
    public Admin(String userId, String name, String email, String phone, 
                String address, String adminLevel) {
        super(userId, name, email, phone, address);
        this.adminLevel = adminLevel;
    }
    
    public String getAdminLevel() { return adminLevel; }
}

// ========== FILE: src/main/java/com/carrental/models/Car.java ==========
