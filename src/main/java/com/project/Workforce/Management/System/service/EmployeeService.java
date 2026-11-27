package com.project.Workforce.Management.System.service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.Workforce.Management.System.ExceptionHandler.EmployeeIdNotFoundException;
import com.project.Workforce.Management.System.ExceptionHandler.NullDataException;
import com.project.Workforce.Management.System.dto.ReQEmployeeDTO;
import com.project.Workforce.Management.System.dto.ResponseEmployeeDTO;
import com.project.Workforce.Management.System.entity.Department;
import com.project.Workforce.Management.System.entity.Employee;
import com.project.Workforce.Management.System.entity.Role;
import com.project.Workforce.Management.System.repository.DepartmentRepository;
import com.project.Workforce.Management.System.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class EmployeeService {
	
	
	private final EmployeeRepository empRepo;
	
	private final ResponseEmployeeDTO responseEmp;
	
	private final DepartmentRepository departmentRepo;
	
	private final PasswordEncoder passwordEncoder;
	
	
	
	public String AddEmployee(ReQEmployeeDTO emp) {

	    Department department = departmentRepo.findById(
	            emp.getDepartment11().getDepartmentId()
	    ).orElseThrow(() -> new RuntimeException("Department Not Found"));

	    Employee employee = ReQEmployeeDTO.convert(emp);

	    if (empRepo.existsByEmail(employee.getEmail())) {
	        return "Account Not Created Email Already Exist";
	    }

	    // Encrypt password using BCrypt
	    employee.setPassword(passwordEncoder.encode(employee.getPassword()));

	    // Assign default role
	    employee.setRole(Role.EMPLOYEE);

	    employee.setDepartment11(department);
	    employee.setDep_name(department.getDepartmentName());

	    empRepo.save(employee);

	    return "Account Created Successfully";
	}
	
	
	
	
	@Cacheable(value = "employeesAlll", key = "'all'")
	public List<Employee> getAll() {

		List<Employee> employees = empRepo.findAll();

		if (employees.isEmpty()) {
			throw new NullDataException("Employee List Is Empty");
		}

		return employees;
	}
	  
	
	@Cacheable(value = "getEmployeeById", key = "#employeeId")
	public Optional<Employee> getEmpById(Long employeeId)  throws EmployeeIdNotFoundException
	{
		if(!empRepo.existsById(employeeId) || employeeId==null)
		{
			throw new EmployeeIdNotFoundException("this id not present");
		}
		return empRepo.findById(employeeId);
	}
	
	@CacheEvict(value = "deleteEmployeeById",key = "#employeeId")
	public String deleteEmployeeById(Long employeeId) throws RuntimeException
	{
		 if(empRepo.existsById(employeeId))
		 {
			 empRepo.deleteById(employeeId);
			 
			 return "Employee deleted Successfully";
		 }
		 else
		 {
			  new EmployeeIdNotFoundException("This Id Not Exist");
		 }
		 
		 return "Employee not found of this Id";
		 
		 
	}

 
	   // 5. Find Employee By Email
    public Optional<ResponseEmployeeDTO> findByEmail(String email) {

        Employee emp = empRepo.findByEmail(email);

        if (emp == null) {
            throw new EmployeeIdNotFoundException(
                    "Employee Not Found With Email: " + email);
        }

        return Optional.of(ResponseEmployeeDTO.convert(emp));
    }
	
 
 
 
 //Optional<Employee> findByEmail(String email);
	
	public Optional<ResponseEmployeeDTO> findByEmployeeCode(String employeecode)
	{
		Employee empp = empRepo.findByEmployeeCode(employeecode);
		
		return Optional.of(responseEmp.convert(empp));
	}
 
	
// List<Employee> findBySalaryBetween(double min , double max);
	
	public List<ResponseEmployeeDTO> findBySalaryBetween(double min, double max)
	{
		List<Employee> list = empRepo.findBySalaryBetween(min, max);
		
		return list.stream().
				map(i -> ResponseEmployeeDTO.convert(i)).
				collect(Collectors.toList());
		
		//return list.stream().map(ResponseEmployeeDTO::convert).toList();
	}

	
	

	
	public List<ResponseEmployeeDTO> findEmployeeWhichIsInITAndSalaryGraterThanFiftyThaousan(double salary)
	{
		List<Employee> list1 = empRepo.findEmployeeWhichIsInITAndSalaryGraterThanFiftyThaousan(salary);
		
		return list1.stream().
				map(i -> ResponseEmployeeDTO.
						convert(i)).collect(Collectors.toList());
			
	}

	@Cacheable(value = "getByName",key = "#firstName")
	public List<ResponseEmployeeDTO> findEmployeeByName(String firstName)
	{
		List<Employee> list3 = empRepo.findEmployeeByName(firstName);
		
		return list3.stream().map(i -> ResponseEmployeeDTO.convert(i)).collect(Collectors.toList());
	}

	
	
	

}
