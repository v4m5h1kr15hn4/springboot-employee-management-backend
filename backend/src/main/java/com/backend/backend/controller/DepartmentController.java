package com.backend.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.backend.entity.DepartmentEntity;
import com.backend.backend.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
	private final DepartmentService departmentService;
	
	public DepartmentController(DepartmentService departmentService) {
		this.departmentService = departmentService;
	}
	
	/*
	 * 
	 */
	
	@PostMapping("/save")
	public DepartmentEntity saveDepartmentController(@RequestBody DepartmentEntity dept) {
		return departmentService.saveDepartmentService(dept);
	}
	
	@GetMapping("/{id}")
	public DepartmentEntity getDepartmentByIdController(@PathVariable Long id) {
		return departmentService.getDepartmentByIdService(id);
	}
	
	@GetMapping("/all")
	public List<DepartmentEntity> getAllEmployeeController(){
		return departmentService.getAllDepartmentService();
	}
	
	@DeleteMapping("/{id}")
	public boolean delete(@PathVariable Long id) {
		return departmentService.deleteById(id);
	}
	
	@PutMapping("/{id}")
	public DepartmentEntity updateDepartmentByIdController(@PathVariable Long id, @RequestBody DepartmentEntity updated) {
		return departmentService.updateDepartmentByIdService(id, updated);
	}
}

