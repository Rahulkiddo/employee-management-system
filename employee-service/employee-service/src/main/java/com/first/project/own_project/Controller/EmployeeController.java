package com.first.project.own_project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.first.project.own_project.DTO.DepartmentDTO;
import com.first.project.own_project.DTO.EmployeeDTO;
import com.first.project.own_project.Service.EmployeeService;
import com.first.project.own_project.Service.KafkaProcuderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employee/api/v1")
public class EmployeeController {

	@Autowired
	EmployeeService employeeService;
	
    private KafkaProcuderService kafkaProcuderService;
	
	public EmployeeController(KafkaProcuderService kafkaProcuderService) {
		this.kafkaProcuderService = kafkaProcuderService;
	}

	@PreAuthorize("hasRole('admin')")
	@GetMapping("")
	public ResponseEntity<?> getAllEmployee() {

		List<EmployeeDTO> employees = employeeService.getAllEmployee();
		return ResponseEntity.ok(employees);
	}
	
	@PreAuthorize("hasRole('manager')")
	@GetMapping("/allDepartment")
	public ResponseEntity<?> getAllDepartment() {

		List<DepartmentDTO> employees = employeeService.getAllDepartment();
		return ResponseEntity.ok(employees);
	}
	
	@PreAuthorize("hasRole('admin')")
	@GetMapping("/by-department/{id}")
	public ResponseEntity<?> getEmployeesByDepartment
	(@PathVariable("id") int departmentId) {

		List<EmployeeDTO> employees = employeeService.getEmployeesByDepartment(departmentId);
		return ResponseEntity.ok(employees);
	}

	@PreAuthorize("hasRole('employee')")
	@GetMapping("/{id}")
	public ResponseEntity<?> getEmployee(@PathVariable int id) {

		EmployeeDTO employee = employeeService.getEmployeeById(id);
		return ResponseEntity.ok(employee);
	}

	@PreAuthorize("hasRole('admin')")
	@PostMapping("")
	public ResponseEntity<?> newEmployee(@Valid @RequestBody EmployeeDTO employee) {
		try {
			String result = employeeService.createEmployee(employee);
			return ResponseEntity.status(HttpStatus.CREATED).body(result);
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid input: " + ex.getMessage());
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Invalid input: " + ex.getMessage());
		}
	}

	@PreAuthorize("hasRole('admin')")
	@PutMapping("/{id}")
	public ResponseEntity<String> updateEmployee(@Valid @RequestBody EmployeeDTO employee, @PathVariable int id) {
		try {
			String result = employeeService.updateEmployee(employee, id);
			String message = String.format("Hi %s, details updated successfully!", employee.getFirstName());
			kafkaProcuderService.sendMessgae(message);
			return ResponseEntity.ok(result);
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error occurred while processing employee with ID " + id);
		}
	}

	@PreAuthorize("hasRole('admin')")
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteEmployee(@PathVariable int id) {
		try {
			String result = employeeService.deleteEmployee(id);
			return ResponseEntity.ok(result);
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Employee with ID " + id + " not found");
		}
	}
}
