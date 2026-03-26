package com.appsoft.springproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.appsoft.springproject.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{

	List<Department> findByDeptNameContaining(String keyword);
}
