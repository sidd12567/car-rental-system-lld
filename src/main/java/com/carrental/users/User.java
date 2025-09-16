package com.carrental.users;

public abstract class User {
    protected String userId;
    protected String name;
    protected String email;
    protected String phone;
    protected String address;
    
    public User(String userId, String name, String email, String phone, String address) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }
    
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}

// ========== FILE: src/main/java/com/carrental/users/Customer.java ==========
