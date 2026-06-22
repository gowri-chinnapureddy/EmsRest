package com.ems.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
	private EmployeeService service;

	public EmployeeController(EmployeeService service) {
		super();
		this.service = service;
	}
	@PostMapping
	public ResponseEntity<?> saveEmployee(@RequestBody Employee employee){
		Employee obj = service.saveEmployee( employee);
		if(obj != null) {
			return new ResponseEntity<>("Employee saved successfully...",HttpStatus.ACCEPTED);
		}else {
			return new ResponseEntity<>("Error in adding employee",HttpStatus.BAD_REQUEST);
		}
	}
	@GetMapping
	public ResponseEntity<?> getAllEmployeees(){
		List<Employee> emplist = service.getAllEmployees();
		return new ResponseEntity<>(emplist,HttpStatus.FOUND);
	}
@GetMapping("/{id}")
public ResponseEntity<?> serchEmployee(@PathVariable Integer id){
	Employee emp = service.searchEmployee(id); 
	if(emp.getId() != null) {
		return new ResponseEntity<>(emp,HttpStatus.FOUND);
	}else {
		return new ResponseEntity<>("Employee not found",HttpStatus.NOT_FOUND);
	}
	
}
@PutMapping
public ResponseEntity<?> serchEmployee(@RequestBody Employee employee){
	Employee emp = service.searchEmployee(employee.getId()); 
	if(emp.getId() != null) {
		service.saveEmployee(employee);
		return new ResponseEntity<>("Employee updated...",HttpStatus.OK);
	}else {
		return new ResponseEntity<>("Invalid Employee id..",HttpStatus.BAD_REQUEST);
	}

}


@DeleteMapping("/{id}")
public ResponseEntity<?> deleteEmployee(@PathVariable Integer id){
	Employee emp = service.searchEmployee(id); 
	if(emp.getId() != null) {
		service.deleteEmployee(id);
		return new ResponseEntity<>("Employee deleted...",HttpStatus.OK);
	}else {
		return new ResponseEntity<>("Employee not found",HttpStatus.NOT_FOUND);
	}
	
}
}
