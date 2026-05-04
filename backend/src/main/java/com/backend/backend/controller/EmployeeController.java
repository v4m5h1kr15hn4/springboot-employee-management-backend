package com.backend.backend.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backend.backend.entity.EmployeeEntity;
import com.backend.backend.responseStructure.ResponseStructure;
import com.backend.backend.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
	private final EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<EmployeeEntity>> saveEmployeeController(@RequestBody EmployeeEntity emp) {
		
		EmployeeEntity employeeEntity = employeeService.saveEmployeeService(emp);
		ResponseStructure<EmployeeEntity> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Data Update Sucessfully");
		rs.setData(employeeEntity);
		
		return new ResponseEntity<ResponseStructure<EmployeeEntity>>(rs, HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{id}")
	public EmployeeEntity getEmployeeByIdController(@PathVariable Long id) {
		return employeeService.getEmployeeByIdService(id);
	}
	
	@GetMapping("/all")
	public List<EmployeeEntity> getAllEmployeeController() {
		return employeeService.getAllEmployeeService();
	}
	
	@PutMapping("/{id}")
	public EmployeeEntity updateEmployeeController(@PathVariable Long id, @RequestBody EmployeeEntity updated) {
		return employeeService.updateEmployeeService(id, updated);
	}
	
	@DeleteMapping("/{id}")
	public boolean delete(@PathVariable Long id) {
		return employeeService.deleteEmployeeService(id);
	}
	
	@GetMapping("/manager/{managerid}")
	public List<EmployeeEntity> getEmployeesByManager(@PathVariable Long managerid){
		return employeeService.getEmployeeByManagerIdService(managerid);
	}
	
	@GetMapping("/page")
//	GET http://localhost:8080/employee/page?page=0&size=5&sortBy=emp_firstname&direction=asc
	public Page<EmployeeEntity> getEmployeeUsingPaginationAndSortingController(
			@RequestParam int page,
			@RequestParam int size,
			@RequestParam String sortBy,
			@RequestParam String direction){
		return employeeService.getEmployeeUsingPaginationAndSortingService(page, size, sortBy, direction);
	}
}

