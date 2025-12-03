package com.example.demo1.controller.employeecontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo1.model.employee.EmployeeDTO;
import com.example.demo1.service.employeeservice.EmployeeService;

@RestController
@RequestMapping("/api/v1/emp")
public class EmployeeController {

    @Autowired
   private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeDTO> save(@RequestBody EmployeeDTO dto){
          EmployeeDTO responseDto = employeeService.save(dto);
      return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public EmployeeDTO getEmployee(@PathVariable Long id){
         return employeeService.getEmployee(id);
    }

    @PutMapping
    public ResponseEntity<EmployeeDTO> update(@RequestBody EmployeeDTO dto){
        EmployeeDTO responseDto = employeeService.update(dto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

     @GetMapping
     public List<EmployeeDTO> getEmployeeByDept(@RequestParam String dept){
         return employeeService.getEmployeeByDept(dept);
     }
    


}
	

