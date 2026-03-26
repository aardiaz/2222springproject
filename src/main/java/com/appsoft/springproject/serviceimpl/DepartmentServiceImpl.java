package com.appsoft.springproject.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appsoft.springproject.model.Department;
import com.appsoft.springproject.repository.DepartmentRepository;
import com.appsoft.springproject.service.DepartmentService;
@Service
public class DepartmentServiceImpl implements DepartmentService {
	
	@Autowired
	private   DepartmentRepository departmentRepository;

	@Override
	public void addDept(Department dept) {
 
		departmentRepository.save(dept);
	}

	@Override
	public void deleteDept(Long deptId) {
		departmentRepository.deleteById(deptId);
		
	}

	@Override
	public void updateDept(Department dept) {
		departmentRepository.save(dept);
	}

	@Override
	public Department getDeptById(Long deptId) {
		 
		return departmentRepository.findById(deptId).get();
	}

	@Override
	public List<Department> getAllDepts() {
		 
		return departmentRepository.findAll();
	}

	@Override
	public List<Department> searchDepts(String keyword) {
		
		return departmentRepository.findByDeptNameContaining(keyword);
	}

}
