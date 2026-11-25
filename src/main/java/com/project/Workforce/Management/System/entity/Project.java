package com.project.Workforce.Management.System.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Project {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long projectId        ;
	private String projectCode      ;
	private String projectName      ;
	private String description      ;
	private LocalDate startDate     ;
	private LocalDate endDate          ;
	private String projectStatus    ;
	private String budget           ;
	private LocalDate createdAt        ;
	private LocalDate updatedAt        ;
	private String employeeProjects ;
	
}