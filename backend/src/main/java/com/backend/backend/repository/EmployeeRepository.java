package com.backend.backend.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.backend.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long>{
	
	List<EmployeeEntity> findByEmpManagerEmpId(long managerId);
	
}
