package com.example.demo1.service.employeeservice;

import java.util.List;

import com.example.demo1.model.employee.EmployeeDTO;

public interface EmployeeService {

	EmployeeDTO save(EmployeeDTO dto);

	EmployeeDTO getEmployee(Long id);

	EmployeeDTO update(EmployeeDTO dto);

	List<EmployeeDTO> getEmployeeByDept(String dept);

	
	
}
