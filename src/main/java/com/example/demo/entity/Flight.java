package com.example.demo.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class Flight {
    
    @Id
    String flightId;
    
    String airlineName;
    
    @NotNull(message="from place is required")
    Airports fromPlace;
    
    @NotNull(message="to place is required")
    Airports toPlace;
    
    @Version
    private Long version;
    
    LocalDateTime flightDateTime;
    
    @Positive(message="Price cannot be negative")
    float price;
    
    @Positive(message = "Available seats must be greater than zero")
    int totalSeats;
    
    int availableSeats;
}