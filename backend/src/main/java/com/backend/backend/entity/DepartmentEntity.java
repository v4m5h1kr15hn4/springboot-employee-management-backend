package com.backend.backend.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

//@Data
@Entity
@Table(name = "departments")
public class DepartmentEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dept_seq")
	@SequenceGenerator(name = "dept_seq", initialValue = 1, allocationSize = 1)
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long deptId;

	@Column
	private String deptName;

	@ManyToOne
	@JoinColumn(name = "locationId")
	private LocationEntity deptLocation;

	@OneToMany(mappedBy = "empDepartment")
	@JsonIgnore
	private List<EmployeeEntity> employees;

	public Long getDeptId() {
		return deptId;
	}

	public void setDeptId(Long deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public LocationEntity getDeptLocation() {
		return deptLocation;
	}

	public void setDeptLocation(LocationEntity deptLocation) {
		this.deptLocation = deptLocation;
	}

	public List<EmployeeEntity> getEmployees() {
		return employees;
	}

	public void setEmployees(List<EmployeeEntity> employees) {
		this.employees = employees;
	}

}
