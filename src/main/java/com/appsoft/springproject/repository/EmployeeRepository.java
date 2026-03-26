package com.appsoft.springproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.appsoft.springproject.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	List<Employee>  findByFnameContaining(String fname);
}
