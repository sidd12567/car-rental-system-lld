package com.carrental.strategies;

import com.carrental.services.PricingStrategy;
import com.carrental.models.Booking;
import com.carrental.models.Car;

public class StandardPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(Booking booking) {
        Car car = booking.getCar();
        
        long days = java.time.Duration.between(
            booking.getActualStartTime(), booking.getActualEndTime()
        ).toDays();
        if (days == 0) days = 1;
        
        double basePrice = days * car.getPricePerDay();
        
        int totalKmLimit = (int) (days * car.getMaxKmPerDay());
        double extraKmCharge = 0;
        
        if (booking.getActualKm() > totalKmLimit) {
            extraKmCharge = (booking.getActualKm() - totalKmLimit) * car.getPricePerKm();
        }
        
        return basePrice + extraKmCharge;
    }
}

// ========== FILE: src/main/java/com/carrental/services/CarRentalSystem.java ==========
