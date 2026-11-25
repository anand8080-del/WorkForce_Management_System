package com.project.Workforce.Management.System.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long departmentId   ;
	private String departmentCode ;
	private String departmentName ;
	private String description    ;
	private String location       ;
	private String createdAt      ;
	private String updatedAt      ;
	
	
	
	@OneToMany(mappedBy = "department11")
	private List<Employee> employee;
	
	
	

}