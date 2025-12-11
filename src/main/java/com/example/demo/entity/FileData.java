package com.example.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection="files")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileData {

	@Id
	private String id;
	
	private String name;
	
	private String type;
	
	private byte imageData[];
}
