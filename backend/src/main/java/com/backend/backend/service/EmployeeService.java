package com.backend.backend.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.backend.backend.dao.EmployeeDao;
import com.backend.backend.entity.EmployeeEntity;
import com.backend.backend.exception.IdValidationException;

@Service
public class EmployeeService {
	
	private final EmployeeDao employeeDao;
	
	public EmployeeService(EmployeeDao employeeDao) {
		this.employeeDao = employeeDao;
	}
	
	
	public EmployeeEntity saveEmployeeService(EmployeeEntity emp) {
		return employeeDao.saveEmployeeDao(emp);
	}
	
	
	public EmployeeEntity getEmployeeByIdService(Long id) {
		if(id >0 ) {
			return employeeDao.getEmployeeByIdDao(id);
		} else {
			throw new IdValidationException("Given Id is Negitive");
		}
	}
	
	public List<EmployeeEntity> getAllEmployeeService(){
		return employeeDao.getAllEmployeeDao();
	}
	
	public EmployeeEntity updateEmployeeService(Long id, EmployeeEntity updated) {
		return employeeDao.updateEmployeeByIdDao(id, updated);
	}
	
	public boolean deleteEmployeeService(Long id) {
		return employeeDao.deleteEmployeeByIdDao(id);
	}
	
	public List<EmployeeEntity> getEmployeeByManagerIdService(Long managerid){
		return employeeDao.getEmployeeByManagerIdDao(managerid);
	}
	
	public Page<EmployeeEntity> getEmployeeUsingPaginationAndSortingService(
			int page,
			int size,
			String sortBy,
			String direction){
		return employeeDao.getEmployeeUsingPaginationAndSortingDao(page, size, sortBy, direction);
	}
}
