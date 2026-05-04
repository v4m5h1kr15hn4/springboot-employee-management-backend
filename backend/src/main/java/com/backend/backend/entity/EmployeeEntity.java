package com.backend.backend.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


//@Data
@Entity
@Table(name= "employees")
public class EmployeeEntity {
	
	
	@Id
//	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
//	@SequenceGenerator(name = "emp_seq", sequenceName = "emp_seq", initialValue = 1234, allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long empId;
	
	@Column(length = 50)
	private String empFirstname;
	
	@Column(length = 50)
	private String empLastname;
	
	@Column(unique = true)
	private String empEmail;
	private Double empSalary;
	
//	Department
	@ManyToOne // Load when needed, not before
	@JoinColumn(name = "departmentId")
	private DepartmentEntity empDepartment;
	
//	Manager (Self)
	@ManyToOne
	@JoinColumn(name="managerId")
	private EmployeeEntity empManager;
	
	
//	Subordinates
	@OneToMany(mappedBy = "empManager")
	@JsonIgnore
	private List<EmployeeEntity> subordinates;

	
	@CreationTimestamp
	private LocalDateTime creation;
	
	@UpdateTimestamp
	private LocalDateTime updation;

	public Long getEmpId() {
		return empId;
	}

	public void setEmpId(Long empId) {
		this.empId = empId;
	}

	public String getEmpFirstname() {
		return empFirstname;
	}

	public void setEmpFirstname(String empFirstname) {
		this.empFirstname = empFirstname;
	}

	public String getEmpLastname() {
		return empLastname;
	}

	public void setEmpLastname(String empLastname) {
		this.empLastname = empLastname;
	}

	public String getEmpEmail() {
		return empEmail;
	}

	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}

	public Double getEmpSalary() {
		return empSalary;
	}

	public void setEmpSalary(Double empSalary) {
		this.empSalary = empSalary;
	}

	public DepartmentEntity getEmpDepartment() {
		return empDepartment;
	}

	public void setEmpDepartment(DepartmentEntity empDepartment) {
		this.empDepartment = empDepartment;
	}

	public EmployeeEntity getEmpManager() {
		return empManager;
	}

	public void setEmpManager(EmployeeEntity empManager) {
		this.empManager = empManager;
	}

	public List<EmployeeEntity> getSubordinates() {
		return subordinates;
	}

	public void setSubordinates(List<EmployeeEntity> subordinates) {
		this.subordinates = subordinates;
	}

	public LocalDateTime getCreation() {
		return creation;
	}

	public void setCreation(LocalDateTime creation) {
		this.creation = creation;
	}

	public LocalDateTime getUpdation() {
		return updation;
	}

	public void setUpdation(LocalDateTime updation) {
		this.updation = updation;
	}
	
	
	
	
	

}
