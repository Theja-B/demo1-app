package com.example.demo1.repository.employee;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo1.entity.employee.Employee;

@Repository

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	List<Employee> findByDepartment(String dept);
	
	List<Employee> findByAge(int age);

}
