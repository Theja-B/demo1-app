package com.example.demo1.service.employeeservice.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo1.entity.employee.Employee;
import com.example.demo1.model.employee.EmployeeDTO;
import com.example.demo1.repository.employee.EmployeeRepository;
import com.example.demo1.service.employeeservice.EmployeeService;

@Service
public class EmployeeServiceImpl  implements EmployeeService{


	@Autowired
	private EmployeeRepository repository;
	
	@Override
	public EmployeeDTO save(EmployeeDTO dto) {
		// TODO Auto-generated method stub
		
		Employee employee=convertDtoToEntity(dto);

		Employee emp=(Employee)repository.save(employee);
		return convertEntityToDto(emp);
	}

	private Employee convertDtoToEntity(EmployeeDTO dto) {
		// TODO Auto-generated method stub
		Employee emp= new Employee();
		emp.setAge(dto.getAge());
		emp.setCity(dto.getCity());
		emp.setDepartment(dto.getDepartment());
		emp.setEmail(dto.getEmail());
		emp.setMobile(dto.getMobile());
		emp.setId(dto.getId());
		emp.setSalary(dto.getSalary());
		emp.setName(dto.getName());
		return emp;
		
	}

	private EmployeeDTO convertEntityToDto(Employee emp) {
		// TODO Auto-generated method stub
		EmployeeDTO dto= new EmployeeDTO();
		dto.setAge(emp.getAge());
		dto.setCity(emp.getCity());
		dto.setDepartment(emp.getDepartment());
		dto.setEmail(emp.getEmail());
		dto.setMobile(emp.getMobile());
		dto.setId(emp.getId());
		dto.setSalary(emp.getSalary());
		dto.setName(emp.getName());
		return dto;
		
	}

	@Override
	public EmployeeDTO getEmployee(Long id) {
		// TODO Auto-generated method stub
		Optional<Employee> optional= repository.findById(id);
		return optional.map(this::convertEntityToDto).orElseGet(EmployeeDTO::new);
		
		}

	@Override
	public EmployeeDTO update(EmployeeDTO dto) {
		
			Employee employee=convertDtoToEntity(dto);
			Employee emp=(Employee)repository.save(employee);
			return convertEntityToDto(emp);
		}

	@Override
	public List<EmployeeDTO> getEmployeeByDept(String dept) {
		//TODO Auto-generated method stub
		List<Employee> list= repository.findByDepartment(dept);
		List<EmployeeDTO> newList= new ArrayList<>();
	list.forEach( e->{
		newList.add(convertEntityToDto(e));
		});
		return newList;

		
	}
	}

	
	

