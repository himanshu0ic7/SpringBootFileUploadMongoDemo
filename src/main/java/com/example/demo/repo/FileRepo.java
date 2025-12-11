package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.FileData;

@Repository
public interface FileRepo extends MongoRepository<FileData, String>{
	public Optional<FileData> findByName(String fileName);
}
