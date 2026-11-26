package com.project.Workforce.Management.System.ssfilentity;

import java.time.LocalDateTime;
import java.time.ZonedDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class UploadFile {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long fileId;
	
	private String fileName;
	
	private String fileType;
	
	private Long fileSize;
	
	@Lob
	@Column(columnDefinition = "LONGBLOB")
	private byte [] actualFile;
	
	private ZonedDateTime timeOfUploadedFile;

}
