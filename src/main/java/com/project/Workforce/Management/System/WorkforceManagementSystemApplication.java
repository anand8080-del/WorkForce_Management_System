package com.project.Workforce.Management.System;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class WorkforceManagementSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkforceManagementSystemApplication.class, args);
	}

}



