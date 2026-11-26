package com.project.Workforce.Management.System.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.validator.constraints.Length;
import org.springframework.stereotype.Component;

import com.project.Workforce.Management.System.entity.Department;
import com.project.Workforce.Management.System.entity.Employee;
import com.project.Workforce.Management.System.entity.Role;
import com.project.Workforce.Management.System.repository.DepartmentRepository;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Component
public class ReQEmployeeDTO {
	
	
	
    private Long employeeId;
    private String employeeCode;
    @NotNull
    private String firstName;
    @NotNull
    private String middleName;
    @NotNull
    private String lastName;
    @Email @NotNull @NotBlank(message = "Write the mail in a Proper Formate")
    private String email;
    @Email@NotNull @Column(unique = true)
    private String personalEmail;
    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Enter a valid 10-digit mobile number")
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String gender;
    private LocalDateTime dateOfJoining;
    private String employmentType;
    private String designation;
    private Double salary;
    private String employeeStatus;
    private String address;
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private String department;
    private Integer projects;
    private Department department11;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
    
   
    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must contain at least 8 characters")
    private String password;
   

    // Converts RequestDTO -> Entity
    public static Employee convert(ReQEmployeeDTO dto) {
        if (dto == null) {
            return null;
        }

        Employee emp = new Employee();
        emp.setEmployeeId(dto.getEmployeeId());
        emp.setEmployeeCode(dto.getEmployeeCode());
        emp.setFirstName(dto.getFirstName());
        emp.setMiddleName(dto.getMiddleName());
        emp.setLastName(dto.getLastName());
        emp.setEmail(dto.getEmail());
        emp.setPersonalEmail(dto.getPersonalEmail());
        emp.setPhoneNumber(dto.getPhoneNumber());
        emp.setDateOfBirth(dto.getDateOfBirth());
        emp.setGender(dto.getGender());
        emp.setDateOfJoining(dto.getDateOfJoining());
        emp.setEmploymentType(dto.getEmploymentType());
        emp.setDesignation(dto.getDesignation());
        emp.setSalary(dto.getSalary());
        emp.setEmployeeStatus(dto.getEmployeeStatus());
        emp.setAddress(dto.getAddress());
        emp.setCity(dto.getCity());
        emp.setState(dto.getState());
        emp.setCountry(dto.getCountry());
        emp.setPostalCode(dto.getPostalCode());
        emp.setDepartment(dto.getDepartment());
        emp.setProjects(dto.getProjects());
        emp.setDepartment11(dto.getDepartment11());
        emp.setPassword(dto.getPassword());
        emp.setRole(dto.getRole());
        
        
        
        return emp;
    }
}
