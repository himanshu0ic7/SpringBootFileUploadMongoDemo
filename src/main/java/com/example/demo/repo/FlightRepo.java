package com.example.demo.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.entity.Flight;

public interface FlightRepo extends MongoRepository<Flight, String> {

}
