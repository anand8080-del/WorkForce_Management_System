package com.project.Workforce.Management.System.dto;

import com.project.Workforce.Management.System.entity.Department;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseDepartmentDTO {

    private Long departmentId;
    private String departmentCode;
    private String departmentName;
    private String description;
    private String location;
    private String createdAt;
    private String updatedAt;

    public static ResponseDepartmentDTO convert(Department department) {

        ResponseDepartmentDTO response = new ResponseDepartmentDTO();

        response.setDepartmentId(department.getDepartmentId());
        response.setDepartmentCode(department.getDepartmentCode());
        response.setDepartmentName(department.getDepartmentName());
        response.setDescription(department.getDescription());
        response.setLocation(department.getLocation());
        response.setCreatedAt(department.getCreatedAt());
        response.setUpdatedAt(department.getUpdatedAt());

        return response;
    }
}