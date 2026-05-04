package com.backend.backend.dao;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.backend.backend.entity.DepartmentEntity;
import com.backend.backend.repository.DepartmentRepository;

@Repository
public class DepartmentDao {
	
	private final DepartmentRepository departmentRepository;
	
	public DepartmentDao(DepartmentRepository departmentRepository) {
		this.departmentRepository = departmentRepository;
	}
	
	public DepartmentEntity saveDepartmentDao(DepartmentEntity dept) {
		return departmentRepository.save(dept);
	}
	
	public DepartmentEntity getDepartmentByIdDao(Long id) {
		Optional<DepartmentEntity> dept = departmentRepository.findById(id);
		
		if(dept.isPresent()) {
			return dept.get();
		} else {
			throw new RuntimeException("Department not Found...");
		}
	}
	
	public List<DepartmentEntity> getAllDepartmentDao(){
		return departmentRepository.findAll();
	}
	
	public boolean deleteDepartmentByIdDao(Long id) {
		if(departmentRepository.existsById(id)) {
			departmentRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}
	
	
	public DepartmentEntity updateDepartmentbyIdDao(Long id, DepartmentEntity updated) {
		DepartmentEntity dept = departmentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Department not found..."));
		
		if(updated.getDeptName() != null)
			dept.setDeptName(updated.getDeptName());
		if(updated.getDeptLocation() != null)
			dept.setDeptLocation(updated.getDeptLocation());
		
		return departmentRepository.save(dept);
	}
}
