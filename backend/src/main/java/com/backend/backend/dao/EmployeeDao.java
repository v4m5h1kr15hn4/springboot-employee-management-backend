package com.backend.backend.dao;

import java.util.List;
import java.util.Optional;

//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.backend.backend.entity.EmployeeEntity;
import com.backend.backend.repository.EmployeeRepository;

@Repository
public class EmployeeDao {
	
//	@Autowired
	
	/*
	 * field injection: (old)
	 * Spring tries to inject dependency
	 * 		If bean exists → injected
	 * 		If NOT found → app FAILS at startup
	 * internally:
	 * 		Spring creates your DAO first
	 * 		Then injects the dependency later
	 * 
	 * 		EmployeeDao dao = new EmployeeDao();
	 * 		dao.employeeRepository = repo;
	 */
	
	
	/*
	 * Constructor injection:
	 * 		Dependency is required at creation time
	 * 		Object cannot exist without it
	 * 
	 * 		new EmployeeDao(repo);
	 */
	private final EmployeeRepository employeeRepository;
	public EmployeeDao(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}
	
	/*
	 * 
	 */
	public EmployeeEntity saveEmployeeDao(EmployeeEntity emp) {
		return employeeRepository.save(emp);
	}
	
	/*
	 * 
	 */
	public EmployeeEntity getEmployeeByIdDao(Long empid) {
		Optional<EmployeeEntity> emp = employeeRepository.findById(empid);
		
		if(emp.isPresent()) {
			EmployeeEntity employeeEntity = emp.get();
			return employeeEntity;
		} else {
			return emp.orElseThrow(() -> new RuntimeException("Employee not found..."));
		}
	}
	
	/*
	 * 
	 */
	public List<EmployeeEntity> getAllEmployeeDao(){
		return employeeRepository.findAll();
	}
	
	/*
	 * 
	 */
	
	public EmployeeEntity updateEmployeeByIdDao(Long id, EmployeeEntity updated) {

	    EmployeeEntity emp = employeeRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));

	    if (updated.getEmpFirstname() != null)
	        emp.setEmpFirstname(updated.getEmpFirstname());

	    if (updated.getEmpLastname() != null)
	        emp.setEmpLastname(updated.getEmpLastname());

	    if (updated.getEmpEmail() != null)
	        emp.setEmpEmail(updated.getEmpEmail());

	    if (updated.getEmpSalary() != null)
	        emp.setEmpSalary(updated.getEmpSalary());

	    if (updated.getEmpDepartment() != null)
	        emp.setEmpDepartment(updated.getEmpDepartment());

	    if (updated.getEmpManager() != null)
	        emp.setEmpManager(updated.getEmpManager());

	    return employeeRepository.save(emp);
	}
	
	/*
	 * 
	 */
	public boolean deleteEmployeeByIdDao(Long empid) {
		
		if(employeeRepository.existsById(empid)) {
			employeeRepository.deleteById(empid);
			return true;
		} else {
			return false;
		}
	}
	
	/*
	 * Bulk Insertion
	 * Haven't used yet
	 */
	
	public List<EmployeeEntity> saveListEmployeeDao(List<EmployeeEntity> emp){
		return employeeRepository.saveAll(emp);
	}
	
	/*
	 * 
	 */
	
	public List<EmployeeEntity> getEmployeeByManagerIdDao(Long managerId){
		return employeeRepository.findByEmpManagerEmpId(managerId);
	}
	
	/*
	 * 
	 */
	
	public Page<EmployeeEntity> getEmployeeUsingPaginationAndSortingDao (int page, int size, String sortBy, String direction){
		Sort sort = direction.equalsIgnoreCase("desc")
				? Sort.by(sortBy).descending()
				: Sort.by(sortBy).ascending();
			
		Pageable pageable = PageRequest.of(page, size, sort);
		return employeeRepository.findAll(pageable);
	}
	
	
}
