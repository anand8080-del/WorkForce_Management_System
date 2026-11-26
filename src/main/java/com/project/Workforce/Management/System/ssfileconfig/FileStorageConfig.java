package com.project.Workforce.Management.System.ssfileconfig;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FileStorageConfig {

	
    @Value("${file.upload-dir}")  //this is decide the uploaded file path, just you need to add that path into the properties
    private String uploadDir;

    public String getUploadDir() {
        return uploadDir;
        
    }
}