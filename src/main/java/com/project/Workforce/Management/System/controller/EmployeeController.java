package com.project.Workforce.Management.System.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.Workforce.Management.System.dto.ReQEmployeeDTO;
import com.project.Workforce.Management.System.dto.ResponseEmployeeDTO;
import com.project.Workforce.Management.System.entity.Employee;
import com.project.Workforce.Management.System.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employeeAPI")
public class EmployeeController {
	
	private final EmployeeService service;
	
	@PostMapping("/addEmployee")
	public ResponseEntity<String> AddEmployee(@Valid @RequestBody ReQEmployeeDTO emp)
	{
		return ResponseEntity.status(HttpStatus.CREATED).body(service.AddEmployee(emp));
	}
	
	
	@GetMapping("/getAllEmployee")
	public ResponseEntity<List<Employee>> getAll()
	{
		return ResponseEntity.status(HttpStatus.OK).body(service.getAll());
	}
	
	
	@GetMapping("/getEmpById/{id}")
	public ResponseEntity<Employee> getEmpById(@PathVariable Long id) {
	    return service.getEmpById(id)
	                  .map(ResponseEntity::ok)
	                  .orElseGet(() -> ResponseEntity.notFound().build());
	}	
	
	
	
	@DeleteMapping("/deleteEmployeeById/{employeeId}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable Long employeeId) {
        String result = service.deleteEmployeeById(employeeId);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/findByEmail")
    public ResponseEntity<ResponseEmployeeDTO> findByEmail(@RequestParam String email) {
        return service.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/findByEmployeeCode")
    public ResponseEntity<ResponseEmployeeDTO> findByEmployeeCode(@RequestParam String employeeCode) {
        return service.findByEmployeeCode(employeeCode)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/findBySalaryBetween")
    public ResponseEntity<List<ResponseEmployeeDTO>> findBySalaryBetween(@RequestParam double min, @RequestParam double max) {
        List<ResponseEmployeeDTO> employees = service.findBySalaryBetween(min, max);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/findItEmployeesAboveSalary")
    public ResponseEntity<List<ResponseEmployeeDTO>> findItEmployeesAboveSalary(@RequestParam double salary) {
        List<ResponseEmployeeDTO> employees = service.findEmployeeWhichIsInITAndSalaryGraterThanFiftyThaousan(salary);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/findByName")
    public ResponseEntity<List<ResponseEmployeeDTO>> findEmployeeByName(@RequestParam String firstName) {
        List<ResponseEmployeeDTO> employees = service.findEmployeeByName(firstName);
        return ResponseEntity.ok(employees);
    }
    

}
