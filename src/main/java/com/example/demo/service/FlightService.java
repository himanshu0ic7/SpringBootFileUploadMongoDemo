package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.example.demo.validation.InvalidAirportCodeException;
import com.example.demo.dto.FlightInventoryRequest;
import com.example.demo.dto.FlightResponse;
import com.example.demo.entity.Flight;
import com.example.demo.repo.FlightRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepo flightRepo;

    public FlightResponse saveFlight(FlightInventoryRequest request) {
    	if (request.getFromPlace().equals(request.getToPlace())) {
            throw new InvalidAirportCodeException("Source and Destination airports cannot be the same");
        }

        Flight flight = new Flight();
        flight.setAirlineName(request.getAirlineName());
        flight.setFromPlace(request.getFromPlace());
        flight.setToPlace(request.getToPlace());
        flight.setFlightDateTime(request.getFlightDateTime());
        
        flight.setPrice(request.getPrice());
        flight.setTotalSeats(request.getTotalSeats());
        flight.setAvailableSeats(request.getTotalSeats());

        Flight savedFlight = flightRepo.save(flight);

        return mapToDTO(savedFlight);
    }

    public List<FlightResponse> saveFlights(List<FlightInventoryRequest> flights) {
    	System.out.println(flights);
    	List<Flight> flightRequests = flights.stream().map(request -> {

            if (request.getFromPlace().toString().equalsIgnoreCase(request.getToPlace().toString())) {
                throw new InvalidAirportCodeException(
                    "Source and Destination airports cannot be the same: " + request.getFromPlace()
                );
            }

            Flight flight = new Flight();
            flight.setAirlineName(request.getAirlineName());
            flight.setFromPlace(request.getFromPlace());
            flight.setToPlace(request.getToPlace());
            flight.setFlightDateTime(request.getFlightDateTime());
            flight.setPrice(request.getPrice());
            flight.setTotalSeats(request.getTotalSeats());
            flight.setAvailableSeats(request.getTotalSeats());

            return flightRepo.save(flight);

        }).collect(Collectors.toList());
        return flightRequests.stream()
                           .map(this::mapToDTO)
                           .collect(Collectors.toList());
    }

    public List<FlightResponse> getAllFlights() {
        return flightRepo.findAll()
                         .stream()
                         .map(this::mapToDTO)
                         .collect(Collectors.toList());
    }

    public FlightResponse getFlight(String id) {
        Flight flight = flightRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
        return mapToDTO(flight);
    }
    
    private FlightResponse mapToDTO(Flight flight) {
        FlightResponse response = new FlightResponse();
        BeanUtils.copyProperties(flight, response);
        response.setFlightId(flight.getFlightId());
        response.setTotalSeats(flight.getTotalSeats());
        response.setFlightDateTime(flight.getFlightDateTime());
        return response;
    }
}
