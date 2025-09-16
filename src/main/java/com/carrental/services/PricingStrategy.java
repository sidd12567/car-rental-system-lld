package com.carrental.services;

import com.carrental.models.Booking;

public interface PricingStrategy {
    double calculatePrice(Booking booking);
}

// ========== FILE: src/main/java/com/carrental/strategies/StandardPricingStrategy.java ==========
