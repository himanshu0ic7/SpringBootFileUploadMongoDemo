package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.FlightInventoryRequest;
import com.example.demo.dto.FlightResponse;
import com.example.demo.entity.Flight;
import com.example.demo.service.FlightService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/flights")
@RequiredArgsConstructor
@Validated
public class FlightController {

    private final FlightService flightService;

    @PostMapping("/add")
    public FlightResponse addFlight(@Valid @RequestBody FlightInventoryRequest flight) {
        return flightService.saveFlight(flight);
    }

    @Autowired
    private ObjectMapper mapper;
    @Autowired
    private jakarta.validation.Validator validator;


    @PostMapping("/add/bulk")
    public List<FlightResponse> addFlights(@RequestParam("file") MultipartFile file) {
        try {
            String content = new String(file.getBytes());

            List<FlightInventoryRequest> requests =
                    mapper.readValue(content, new TypeReference<List<FlightInventoryRequest>>() {});

            for (FlightInventoryRequest req : requests) {
                var violations = validator.validate(req);
                if (!violations.isEmpty()) {
                    StringBuilder sb = new StringBuilder("Validation failed: ");
                    violations.forEach(v -> 
                        sb.append(v.getPropertyPath()).append(" - ").append(v.getMessage()).append("; ")
                    );
                    throw new RuntimeException(sb.toString());
                }
            }
            
            return flightService.saveFlights(requests);

        } catch (Exception e) {
            throw new RuntimeException("Failed to process uploaded JSON file: " + e.getMessage());
        }
    }


    public List<FlightResponse> getAllFlights() {
        return flightService.getAllFlights();
    }

    @GetMapping("/{id}")
    public FlightResponse getFlight(@PathVariable String id) {
        return flightService.getFlight(id);
    }
}
