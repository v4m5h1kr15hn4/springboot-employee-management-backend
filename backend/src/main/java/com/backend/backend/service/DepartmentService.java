package com.backend.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.backend.backend.dao.DepartmentDao;
import com.backend.backend.entity.DepartmentEntity;

@Service
public class DepartmentService {
	
	private final DepartmentDao departmentDao;
	
	public DepartmentService(DepartmentDao departmentDao) {
		this.departmentDao = departmentDao;
	}
	
	public DepartmentEntity saveDepartmentService(DepartmentEntity dept) {
		return departmentDao.saveDepartmentDao(dept);
	}
	
	public DepartmentEntity getDepartmentByIdService(Long id) {
		return departmentDao.getDepartmentByIdDao(id);
	}
	
	public List<DepartmentEntity> getAllDepartmentService(){
		return departmentDao.getAllDepartmentDao();
	}
	
	public boolean deleteById(Long id) {
		return departmentDao.deleteDepartmentByIdDao(id);
	}
	
	public DepartmentEntity updateDepartmentByIdService(Long id, DepartmentEntity updated) {
		return departmentDao.updateDepartmentbyIdDao(id, updated);
	}
}
