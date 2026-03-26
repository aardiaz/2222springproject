package com.appsoft.springproject.service;

import java.util.List;

import com.appsoft.springproject.model.Department;

public interface DepartmentService {

	void addDept(Department dept);

	void deleteDept(Long deptId);

	void updateDept(Department dept);

	Department getDeptById(Long deptId);

	List<Department> getAllDepts();

	List<Department> searchDepts(String keyword);
}
