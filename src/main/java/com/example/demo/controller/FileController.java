package com.example.demo.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.http.MediaType;

import com.example.demo.entity.FileData;
import com.example.demo.service.FileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class FileController {
	
	
	private final FileService fileService;
	
	@PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) throws Exception {
        return fileService.uploadFile(file);
    }

	@GetMapping("/download/{id}")
	public ResponseEntity<byte[]> download(@PathVariable String id) {

	    FileData data = fileService.getFile(id);

	    return ResponseEntity.ok()
	            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + data.getName() + "\"")
	            .contentType(MediaType.parseMediaType(data.getType()))
	            .body(data.getImageData());
	}

}
