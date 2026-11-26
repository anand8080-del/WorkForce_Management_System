package com.project.Workforce.Management.System.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.project.Workforce.Management.System.dto.ReQEmployeeDTO;
import com.project.Workforce.Management.System.entity.Employee;

import jakarta.transaction.Transactional;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	
	//Query methods 
	
      Employee  findByEmail(String email);
	//this is findBy and existsBy is mainly used for write the Query methods in Spring Data Jpa
	boolean existsByEmail(String email);
	
	 Employee findByEmployeeCode(String employee_code);  
	
	List<Employee> findBySalaryBetween(double min , double max);
	
	
	
	//JPQL Queries
	
	@Query("select e from Employee e where e.salary > :salary")
	List<Employee> findEmployeesGraterThanSalary(@Param("salary") double salary);
	
	@Query("SELECT e FROM Employee e WHERE e.department = 'IT' AND e.salary > :salary")
	List<Employee> findEmployeeWhichIsInITAndSalaryGraterThanFiftyThaousan(@Param("salary") double salary);
	
	//Native Query
	
	@Modifying
	@Transactional
	@Query(value = "select * from Employee where first_name= :firstName", nativeQuery = true)
	List<Employee> findEmployeeByName(@Param("firstName") String firstName);
	
	

	
	
	
}
