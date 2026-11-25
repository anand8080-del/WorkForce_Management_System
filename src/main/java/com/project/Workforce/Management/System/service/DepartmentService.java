package com.project.Workforce.Management.System.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.project.Workforce.Management.System.dto.ResponseDepartmentDTO;
import com.project.Workforce.Management.System.entity.Department;
import com.project.Workforce.Management.System.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class DepartmentService {
	
     private final DepartmentRepository departmentRepo;
     
     
     //save department SuccessFully
     public String addDepartment(Department dep)
     {
    	 departmentRepo.save(dep);
    	 
    	 return "department save Successfully";
     }
     
  // 1. Get Department By Code
     public ResponseDepartmentDTO getDepartmentByCode(String departmentCode) {

         Optional<Department> department = departmentRepo.findByDepartmentCode(departmentCode);

         if (department.isPresent()) {
             return ResponseDepartmentDTO.convert(department.get());
         }

         return null;
     }


     // 2. Search Department By Name
     public List<ResponseDepartmentDTO> searchDepartmentByName(String departmentName) {

         List<Department> departments = departmentRepo.findByDepartmentNameContainingIgnoreCase(departmentName);

         return departments.stream()
                 .map(ResponseDepartmentDTO::convert)
                 .collect(Collectors.toList());
     }


     // 3. Get Departments By Location
     public List<ResponseDepartmentDTO> getDepartmentsByLocation(String location) {

         List<Department> departments =
                 departmentRepo.findByLocationContainingIgnoreCase(location);

         return departments.stream()
                 .map(ResponseDepartmentDTO::convert)
                 .collect(Collectors.toList());
     }


     // 4. Get Employee Count By Department
     public int getEmployeeCountByDepartment(Long departmentId) {

         Optional<Department> department =
                 departmentRepo.findById(departmentId);

         if (department.isPresent()) {
             return department.get().getEmployee().size();
         }

         return 0;
     }


     // 5. Get Departments Without Employees
     public List<ResponseDepartmentDTO> getDepartmentsWithNoEmployees() {

         List<Department> departments =
                 departmentRepo.findByEmployeeIsEmpty();

         return departments.stream()
                 .map(ResponseDepartmentDTO::convert)
                 .collect(Collectors.toList());
     }


     // 6. Check Department Code Exists
     public boolean existsByDepartmentCode(String departmentCode) {

         boolean exists =
                 departmentRepo.existsByDepartmentCode(departmentCode);

         return exists;
     }
     
}