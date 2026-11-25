package com.project.Workforce.Management.System.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class EmployeeProfile {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)	
private Long profileId               ;
private String profilePictureUrl     ;
private String emergencyContactName  ; 
private String emergencyContactNumber;
private String bloodGroup            ;
private String maritalStatus         ;
private String nationality           ;
private String highestQualification  ;
private String universityName        ;
private LocalDate graduationYear     ;
private String skills                ;
private String linkedInProfile       ;
private String employee              ;

}