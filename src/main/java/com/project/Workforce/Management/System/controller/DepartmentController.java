
package com.project.Workforce.Management.System.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.project.Workforce.Management.System.dto.ResponseDepartmentDTO;
import com.project.Workforce.Management.System.entity.Department;
import com.project.Workforce.Management.System.service.DepartmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    
    // 1. Save Department
    @PostMapping("/AddDepartment")
    public ResponseEntity<String> addDepartment(@RequestBody Department dep) {

        String response = departmentService.addDepartment(dep);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 2. Get Department By Code
    @GetMapping("/code/{departmentCode}")
    public ResponseEntity<ResponseDepartmentDTO> getDepartmentByCode( @PathVariable String departmentCode) {

        ResponseDepartmentDTO department = departmentService.getDepartmentByCode(departmentCode);

        return ResponseEntity.ok(department);
    }
    
    
    
    

    // 3. Search Department By Name
    @GetMapping("/search")
    public ResponseEntity<List<ResponseDepartmentDTO>> searchDepartmentByName( @RequestParam String departmentName) {

        List<ResponseDepartmentDTO> departments = departmentService.searchDepartmentByName(departmentName);

        return ResponseEntity.ok(departments);
    }

    // 4. Get Departments By Location
    @GetMapping("/location/{location}")
    public ResponseEntity<List<ResponseDepartmentDTO>> getDepartmentsByLocation(@PathVariable String location) {

        List<ResponseDepartmentDTO> departments = departmentService.getDepartmentsByLocation(location);

        return ResponseEntity.ok(departments);
    }

    // 5. Get Employee Count By Department
    @GetMapping("/{departmentId}/employee-count")
    public ResponseEntity<Integer> getEmployeeCountByDepartment(
            @PathVariable Long departmentId) {

        int count = departmentService.getEmployeeCountByDepartment(departmentId);

        return ResponseEntity.ok(count);
    }

    // 6. Get Departments Without Employees
    @GetMapping("/without-employees")
    public ResponseEntity<List<ResponseDepartmentDTO>> getDepartmentsWithNoEmployees() {

        List<ResponseDepartmentDTO> departments = departmentService.getDepartmentsWithNoEmployees();

        return ResponseEntity.ok(departments);
    }

    // 7. Check Department Code Exists
    @GetMapping("/exists/{departmentCode}")
    public ResponseEntity<Boolean> existsByDepartmentCode(@PathVariable String departmentCode) {

        boolean exists = departmentService.existsByDepartmentCode(departmentCode);

        return ResponseEntity.ok(exists);
    }
}
