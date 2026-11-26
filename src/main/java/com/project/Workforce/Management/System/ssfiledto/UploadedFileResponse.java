package com.project.Workforce.Management.System.ssfiledto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UploadedFileResponse {

	private String fileName;
	
	private Long fileSize;
}
