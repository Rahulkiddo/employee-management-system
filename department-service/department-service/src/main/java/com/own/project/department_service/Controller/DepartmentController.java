package com.own.project.department_service.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.own.project.department_service.Model.Department;
import com.own.project.department_service.Service.DepartmentService;

@RestController
@RequestMapping("/department/api/v1")
public class DepartmentController {

	@Autowired
	DepartmentService departmentService;

	@GetMapping("")
	public ResponseEntity<?> getAllDepartment() {
		List<Department> allDept = departmentService.getAllDepartments();
		return ResponseEntity.ok(allDept);
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getDepartmentById(@PathVariable int id) {
		Department dept = departmentService.getDepartmentById(id);
		return ResponseEntity.ok(dept);
	}

	@PostMapping("")
	public ResponseEntity<?> newDepartment(@RequestBody Department department) {
		try {
			String result = departmentService.newDepartment(department);
			return ResponseEntity.status(HttpStatus.CREATED).body(result);
		} catch (IllegalArgumentException ex) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid input: " + ex.getMessage());
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Invalid input: " + ex.getMessage());
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<String> updateDepartment(@RequestBody Department department, @PathVariable int id) {
		try {
			String result = departmentService.updateDepartment(department, id);
			return ResponseEntity.ok(result);
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error occurred while processing employee with ID " + id);
		}

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteDepartmentById(@PathVariable int id) {
		try {
			String result = departmentService.deleteDepartmentById(id);
			return ResponseEntity.ok(result);
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Employee with ID " + id + " not found");
		}
	}
}
