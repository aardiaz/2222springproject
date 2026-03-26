package com.appsoft.springproject.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.appsoft.springproject.model.Employee;
import com.appsoft.springproject.repository.EmployeeRepository;
import com.appsoft.springproject.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements  EmployeeService {
	
	
	@Autowired
	private EmployeeRepository employeeRepository;

	@Override
	public void addEmp(Employee emp) {
		employeeRepository.save(emp);
	}

	@Override
	public void deleteEmp(Long eid) {
		
		employeeRepository.deleteById(eid);
	}

	@Override
	public void updateEmp(Employee emp) {
		employeeRepository.save(emp);
	}

	@Override
	public Employee getEmpById(Long eId) {
		 
		return employeeRepository.findById(eId).get();
	}

	@Override
	public List<Employee> getAllEmps() {
		 
		return employeeRepository.findAll();
	}

	@Override
	public List<Employee> searchEmps(String keyword) {
		 
		return employeeRepository.findByFnameContaining(keyword);
	}

}
