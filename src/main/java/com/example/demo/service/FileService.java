package com.example.demo.service;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.FileData;
import com.example.demo.repo.FileRepo;

@Service
public class FileService {
	
	@Autowired
	FileRepo fileRepo;
	
	public String uploadFile(MultipartFile file) throws IOException {

        FileData data = FileData.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .imageData(file.getBytes())
                .build();

        FileData saved = fileRepo.save(data);

        return saved.getId();
    }
	
	public FileData getFile(String id) {
	    return fileRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("File not found"));
	}
}
