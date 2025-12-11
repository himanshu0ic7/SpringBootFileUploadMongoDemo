package com.example.demo.dto;

import java.time.LocalDateTime;

import com.example.demo.entity.Airports;

import lombok.Data;

@Data
public class FlightResponse {
    private String flightId;
    private String airlineName;
    private Airports fromPlace;
    private Airports toPlace;
    private LocalDateTime flightDateTime;
    private float price;
    private Integer availableSeats;
    private Integer totalSeats;
}
