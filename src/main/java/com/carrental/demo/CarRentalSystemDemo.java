package com.carrental.demo;

import com.carrental.services.CarRentalSystem;
import com.carrental.models.*;
import com.carrental.users.Customer;
import com.carrental.enums.CarType;
import java.time.LocalDateTime;
import java.util.List;

public class CarRentalSystemDemo {
    public static void main(String[] args) {
        CarRentalSystem system = new CarRentalSystem();
        
        // Add cars
        Car car1 = new Car("CAR001", "Maruti", "Swift", 2022, "MH01AB1234", 
                          CarType.HATCHBACK, 1500, 10, "Mumbai", 150);
        Car car2 = new Car("CAR002", "Honda", "City", 2023, "MH01CD5678", 
                          CarType.SEDAN, 2500, 12, "Mumbai", 200);
        
        system.addCar(car1);
        system.addCar(car2);
        
        // Add customer
        Customer customer = new Customer("CUST001", "John Doe", "john@email.com", 
                                       "9876543210", "Mumbai", "DL123456789");
        system.addCustomer(customer);
        
        // Search cars
        SearchCriteria criteria = new SearchCriteria(CarType.HATCHBACK, "Mumbai", 
                                                    LocalDateTime.now().plusDays(1), 
                                                    LocalDateTime.now().plusDays(3), 2000);
        
        List<Car> availableCars = system.searchCars(criteria);
        System.out.println("Available cars: " + availableCars.size());
        
        // Create booking
        if (!availableCars.isEmpty()) {
            Booking booking = system.createBooking("CUST001", availableCars.get(0).getCarId(),
                                                  LocalDateTime.now().plusDays(1),
                                                  LocalDateTime.now().plusDays(3), 300);
            
            if (booking != null) {
                System.out.println("Booking created: " + booking.getBookingId());
                
                // Process payment and confirm
                Payment payment = new Payment("PAY001", booking.getBookingId(), 
                                            3000, "Credit Card");
                system.confirmBooking(booking.getBookingId(), payment);
                
                System.out.println("Booking confirmed!");
            }
        }
    }
}