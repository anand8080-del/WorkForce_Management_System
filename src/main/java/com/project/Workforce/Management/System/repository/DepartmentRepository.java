package com.project.Workforce.Management.System.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.Workforce.Management.System.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Department> findByDepartmentCode(String departmentCode);

    List<Department> findByDepartmentNameContainingIgnoreCase(String departmentName);

    List<Department> findByLocationContainingIgnoreCase(String location);

    boolean existsByDepartmentCode(String departmentCode);

    List<Department> findByEmployeeIsEmpty();

}