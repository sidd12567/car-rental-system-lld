package com.carrental.services;

import com.carrental.models.*;
import com.carrental.users.*;
import com.carrental.enums.*;
import com.carrental.strategies.StandardPricingStrategy;
import java.time.LocalDateTime;
import java.util.*;

public class CarRentalSystem {
    private Map<String, Car> cars;
    private Map<String, Customer> customers;
    private Map<String, Booking> bookings;
    private Map<String, Admin> admins;
    private PricingStrategy pricingStrategy;
    
    public CarRentalSystem() {
        this.cars = new HashMap<>();
        this.customers = new HashMap<>();
        this.bookings = new HashMap<>();
        this.admins = new HashMap<>();
        this.pricingStrategy = new StandardPricingStrategy();
    }
    
    public void addCar(Car car) {
        cars.put(car.getCarId(), car);
    }
    
    public void removeCar(String carId) {
        cars.remove(carId);
    }
    
    public Car getCar(String carId) {
        return cars.get(carId);
    }
    
    public void addCustomer(Customer customer) {
        customers.put(customer.getUserId(), customer);
    }
    
    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }
    
    public List<Car> searchCars(SearchCriteria criteria) {
        List<Car> availableCars = new ArrayList<>();
        
        for (Car car : cars.values()) {
            if (isCarAvailable(car, criteria.getStartTime(), criteria.getEndTime()) &&
                matchesCriteria(car, criteria)) {
                availableCars.add(car);
            }
        }
        
        return availableCars;
    }
    
    private boolean isCarAvailable(Car car, LocalDateTime startTime, LocalDateTime endTime) {
        if (!car.isAvailable()) {
            return false;
        }
        
        for (Booking booking : bookings.values()) {
            if (booking.getCar().getCarId().equals(car.getCarId()) &&
                booking.getStatus() != BookingStatus.CANCELLED &&
                booking.getStatus() != BookingStatus.COMPLETED) {
                
                if (!(endTime.isBefore(booking.getStartTime()) || 
                      startTime.isAfter(booking.getEndTime()))) {
                    return false;
                }
            }
        }
        
        return true;
    }
    
    private boolean matchesCriteria(Car car, SearchCriteria criteria) {
        if (criteria.getCarType() != null && car.getCarType() != criteria.getCarType()) {
            return false;
        }
        
        if (criteria.getLocation() != null && !car.getLocation().equals(criteria.getLocation())) {
            return false;
        }
        
        if (criteria.getMaxPricePerDay() > 0 && car.getPricePerDay() > criteria.getMaxPricePerDay()) {
            return false;
        }
        
        return true;
    }
    
    public Booking createBooking(String customerId, String carId, LocalDateTime startTime, 
                                LocalDateTime endTime, int estimatedKm) {
        Customer customer = customers.get(customerId);
        Car car = cars.get(carId);
        
        if (customer == null || car == null || !isCarAvailable(car, startTime, endTime)) {
            return null;
        }
        
        String bookingId = generateBookingId();
        Booking booking = new Booking(bookingId, customer, car, startTime, endTime, estimatedKm);
        
        bookings.put(bookingId, booking);
        customer.addBooking(booking);
        car.setStatus(CarStatus.BOOKED);
        
        return booking;
    }
    
    public boolean confirmBooking(String bookingId, Payment payment) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            return false;
        }
        
        booking.setPayment(payment);
        booking.setStatus(BookingStatus.CONFIRMED);
        payment.setStatus(PaymentStatus.PAID);
        payment.setPaymentTime(LocalDateTime.now());
        
        return true;
    }
    
    public boolean startRental(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null || booking.getStatus() != BookingStatus.CONFIRMED) {
            return false;
        }
        
        booking.setActualStartTime(LocalDateTime.now());
        booking.setStatus(BookingStatus.IN_PROGRESS);
        
        return true;
    }
    
    public boolean endRental(String bookingId, int actualKm) {
        Booking booking = bookings.get(bookingId);
        if (booking == null || booking.getStatus() != BookingStatus.IN_PROGRESS) {
            return false;
        }
        
        booking.setActualEndTime(LocalDateTime.now());
        booking.setActualKm(actualKm);
        booking.setStatus(BookingStatus.COMPLETED);
        
        double totalAmount = pricingStrategy.calculatePrice(booking);
        booking.setTotalAmount(totalAmount);
        
        booking.getCar().setStatus(CarStatus.AVAILABLE);
        
        return true;
    }
    
    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            return false;
        }
        
        booking.setStatus(BookingStatus.CANCELLED);
        booking.getCar().setStatus(CarStatus.AVAILABLE);
        
        if (booking.getPayment() != null && 
            booking.getPayment().getStatus() == PaymentStatus.PAID) {
            booking.getPayment().setStatus(PaymentStatus.REFUNDED);
        }
        
        return true;
    }
    
    private String generateBookingId() {
        return "BOOK_" + System.currentTimeMillis();
    }
    
    public List<Booking> getBookingsByCustomer(String customerId) {
        List<Booking> customerBookings = new ArrayList<>();
        for (Booking booking : bookings.values()) {
            if (booking.getCustomer().getUserId().equals(customerId)) {
                customerBookings.add(booking);
            }
        }
        return customerBookings;
    }
    
    public Map<String, Car> getAllCars() {
        return new HashMap<>(cars);
    }
    
    public Map<String, Booking> getAllBookings() {
        return new HashMap<>(bookings);
    }
}

// ========== FILE: src/main/java/com/carrental/demo/CarRentalSystemDemo.java ==========
