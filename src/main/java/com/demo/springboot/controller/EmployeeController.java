package com.demo.springboot.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.springboot.exception.ResourceNotFoundException;
import com.demo.springboot.model.Employee;
import com.demo.springboot.repository.EmployeeRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/v1/")
public class EmployeeController {
   
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@GetMapping("/employees")
	public List<Employee> getAllEmployees(){
		return employeeRepository.findAll();
	}
	
	@PostMapping("/employees")
	public Employee createEmployee(@RequestBody  Employee emp) {
		return employeeRepository.save(emp);
	}
	
	@GetMapping("/employees/{id}")
	public ResponseEntity<Employee>  getEmployeebyID(@PathVariable   Long id) {
		Employee emp = employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not exist with id:"+ id));
	    return ResponseEntity.ok(emp);
	}
	
	@PutMapping("/employees/{id}")
	public ResponseEntity<Employee> updateEmployeeByID(@PathVariable Long id,@RequestBody Employee empDetails){
		Employee emp = employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee not exist with id:"+ id));
         emp.setFirstname(empDetails.getFirstname());
         emp.setLastname(empDetails.getLastname());
         emp.setEmailId(empDetails.getEmailId());
         
         Employee emp1 = employeeRepository.save(emp) ;
        return ResponseEntity.ok(emp1);
    }
	
	
	@DeleteMapping("employees/{id}")
	 public ResponseEntity<Map<String,Boolean>> deleteEmployee(@PathVariable Long id){
		Employee employee = employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee not Exist with this id"+id));
		employeeRepository.delete(employee);
		Map<String,Boolean> response= new HashMap<>(); 
		response.put("Deleted", Boolean.TRUE);
		return ResponseEntity.ok(response);
	}
	
	
	
}
