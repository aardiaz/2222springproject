package com.appsoft.springproject.service;

import java.util.List;

import com.appsoft.springproject.model.Employee;

public interface EmployeeService {
	

	void addEmp(Employee emp);

	void deleteEmp(Long eid);

	void updateEmp(Employee emp);

	Employee getEmpById(Long eId);

	List<Employee> getAllEmps();

	List<Employee> searchEmps(String keyword);

}
