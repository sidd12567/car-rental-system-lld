package com.carrental.config;

import com.carrental.services.CarRentalSystem;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    
    @Bean
    public CarRentalSystem carRentalSystem() {
        return new CarRentalSystem();
    }
}

// ========== FILE: src/main/java/com/carrental/dto/CarRequest.java ==========
