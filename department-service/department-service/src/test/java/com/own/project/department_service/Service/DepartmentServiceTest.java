package com.own.project.department_service.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import com.own.project.department_service.Exception.DepartmentNotFoundException;
import com.own.project.department_service.Model.Department;
import com.own.project.department_service.Repository.DepartmentRepository;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

	@Mock
	DepartmentRepository departmentRepository;

	@InjectMocks
	DepartmentService departmentService;

	@BeforeEach
	void setup() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void getAllDepartments_shouldReturnList() {
		Department dept = new Department();
		dept.setDepartment_id(1);
		dept.setDepartment_name("IT");
		dept.setDepartment_head("Justin");

		when(departmentRepository.findAll()).thenReturn(List.of(dept));

		List<Department> result = departmentService.getAllDepartments();

		assertEquals(1, result.size());
		assertEquals("IT", result.get(0).getDepartment_name());
	}

	@Test
	void getAllDepartments_shouldThrowExceptionWhenEmpty() {
		when(departmentRepository.findAll()).thenReturn(List.of());

		assertThrows(DepartmentNotFoundException.class, () -> departmentService.getAllDepartments());
	}

	@Test
	void getDepartmentById_shouldReturnDepartment() {
		Department dept = new Department();
		dept.setDepartment_id(1);
		dept.setDepartment_name("IT");
		dept.setDepartment_head("Justin");

		when(departmentRepository.findById(1)).thenReturn(Optional.of(dept));

		Department result = departmentService.getDepartmentById(1);

		assertEquals("IT", result.getDepartment_name());
	}

	@Test
	void getDepartmentById_shouldThrowExceptionWhenNotFound() {
		when(departmentRepository.findById(99)).thenReturn(Optional.empty());

		assertThrows(DepartmentNotFoundException.class, () -> departmentService.getDepartmentById(99));
	}

	@Test
	void createDepartmentSuccessfully() {

		Department dept = new Department();
		dept.setDepartment_id(1);
		dept.setDepartment_name("IT");
		dept.setDepartment_head("Justin");

		Mockito.when(departmentRepository.save(Mockito.any(Department.class))).thenReturn(dept);
		departmentService.newDepartment(dept);

		assertEquals(1, dept.getDepartment_id());
		assertEquals("IT", dept.getDepartment_name());

		assertEquals("Justin", dept.getDepartment_head());
	}

	@Test
	void newDepartment_shouldThrowExceptionWhenRepositoryFails() {
		Department dept = new Department();
		dept.setDepartment_id(1);
		dept.setDepartment_name("IT");
		dept.setDepartment_head("Justin");

		when(departmentRepository.save(any(Department.class))).thenThrow(new RuntimeException("DB error"));

		assertThrows(RuntimeException.class, () -> departmentService.newDepartment(dept));
	}

	@Test
	void updateDepartment_shouldUpdateSuccessfully() {
		Department existing = new Department();
		existing.setDepartment_id(1);
		existing.setDepartment_name("IT");
		existing.setDepartment_head("Justin");

		Department updated = new Department();
		updated.setDepartment_id(1);
		updated.setDepartment_name("HR");
		updated.setDepartment_head("Alice");

		when(departmentRepository.findById(1)).thenReturn(Optional.of(existing));
		when(departmentRepository.save(any(Department.class))).thenReturn(updated);

		String result = departmentService.updateDepartment(updated, 1);

		assertEquals("Department Updated Successfully", result);
	}

	@Test
	void updateDepartment_shouldThrowExceptionWhenNotFound() {
		Department department = new Department();
		department.setDepartment_id(1);
		department.setDepartment_name("HR");
		department.setDepartment_head("Alice");

		when(departmentRepository.findById(1)).thenReturn(Optional.empty());

		assertThrows(RuntimeException.class, () -> departmentService.updateDepartment(department, 1));
	}

	@Test
	void deleteDepartmentById_shouldDeleteSuccessfully() {
		Department department = new Department();
		department.setDepartment_id(1);
		department.setDepartment_name("HR");
		department.setDepartment_head("Alice");

		when(departmentRepository.findById(1)).thenReturn(Optional.of(department));
		doNothing().when(departmentRepository).deleteById(1);

		String result = departmentService.deleteDepartmentById(1);

		assertEquals("Department Deleted Successfully", result);
	}

	@Test
	void deleteDepartmentById_shouldThrowExceptionWhenNotFound() {
		when(departmentRepository.findById(1)).thenReturn(Optional.empty());

		assertThrows(RuntimeException.class, () -> departmentService.deleteDepartmentById(1));
	}

}
