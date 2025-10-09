package com.own.project.department_service.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.own.project.department_service.Exception.DepartmentNotFoundException;
import com.own.project.department_service.Model.Department;
import com.own.project.department_service.Repository.DepartmentRepository;


@Service
public class DepartmentService {
	
	@Autowired
	DepartmentRepository departmentRepository;

	public List<Department> getAllDepartments() {
		List<Department> departments = departmentRepository.findAll();

		if (departments.isEmpty()) {
			throw new DepartmentNotFoundException("No departments found");
		}
		return departments;
	}

	public Department getDepartmentById(int id){
		Department dept = departmentRepository.findById(id)
				.orElseThrow(() -> new DepartmentNotFoundException("Department id:" +id+" not found"));
		return dept;
	}

	public String newDepartment(Department department) {
		departmentRepository.save(department);
		return "New Department Created Successfully";
	}

	public String updateDepartment(Department department, int id) {
		
			Department existingDept = departmentRepository.findById(id)
					.orElseThrow(() -> new RuntimeException("Department with ID " + id + " not found"));

			if (id == existingDept.getDepartment_id()) {
				existingDept.setDepartment_name(department.getDepartment_name());
				existingDept.setDepartment_id(department.getDepartment_id());
				existingDept.setDepartment_head(department.getDepartment_head());
				existingDept.setContact_email(department.getContact_email());
				existingDept.setContact_number(department.getContact_number());
			}
			departmentRepository.save(existingDept);
			return "Department Updated Successfully";
	}

	public String deleteDepartmentById(int id) {

		Department existingDept = departmentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Department not found"));

		if (id == existingDept.getDepartment_id()) {
			departmentRepository.deleteById(id);
		}
		return "Department Deleted Successfully";
	}

}
