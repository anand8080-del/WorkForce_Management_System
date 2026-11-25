package com.project.Workforce.Management.System.dto;

import java.io.Serializable;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.project.Workforce.Management.System.entity.Employee;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Component
public class ResponseEmployeeDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long employeeId;
    private String employeeCode;
    private String firstName;
    private String middleName;
    private String lastName;
    private String email;
    private String personalEmail;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String gender;
    private String employmentType;
    private String designation;
    private double salary; // Match the exact type used in your Employee entity
    private String employeeStatus;

    // Converts Entity -> DTO
    public static ResponseEmployeeDTO convert(Employee emp) {
        if (emp == null) {
            return null;
        }

        ResponseEmployeeDTO dto = new ResponseEmployeeDTO();
        dto.setEmployeeId(emp.getEmployeeId());
        dto.setEmployeeCode(emp.getEmployeeCode());
        dto.setFirstName(emp.getFirstName());
        dto.setMiddleName(emp.getMiddleName());
        dto.setLastName(emp.getLastName());
        dto.setEmail(emp.getEmail());
        dto.setPersonalEmail(emp.getPersonalEmail());
        dto.setPhoneNumber(emp.getPhoneNumber());
        dto.setDateOfBirth(emp.getDateOfBirth());
        dto.setGender(emp.getGender());
        dto.setEmploymentType(emp.getEmploymentType());
        dto.setDesignation(emp.getDesignation());
        dto.setSalary(emp.getSalary());
        dto.setEmployeeStatus(emp.getEmployeeStatus());

        return dto;
    }
    
}
