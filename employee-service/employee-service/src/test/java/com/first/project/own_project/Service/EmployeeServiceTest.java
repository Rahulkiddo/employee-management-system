package com.first.project.own_project.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.first.project.own_project.DTO.DepartmentDTO;
import com.first.project.own_project.DTO.EmployeeDTO;
import com.first.project.own_project.Exception.EmployeeNotFoundException;
import com.first.project.own_project.Feign.DepartmentInterface;
import com.first.project.own_project.Model.Employee;
import com.first.project.own_project.Repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

	@Mock
	EmployeeRepository employeeRepository;

	@Mock
	DepartmentInterface departmentInterface;

	@InjectMocks
	EmployeeServiceImpl employeeService;

	@Test
	void createEmployee_Successfully() {

		EmployeeDTO empDTO = new EmployeeDTO();
		empDTO.setFirstName("Rahul");
		empDTO.setLastName("R");
		empDTO.setAge(26);

		Employee emp = new Employee();
		emp.setFirstName("Rahul");
		emp.setLastName("R");
		emp.setAge(26);

		Mockito.when(employeeRepository.save(Mockito.any(Employee.class))).thenReturn(emp);
		employeeService.createEmployee(empDTO);

		assertEquals(empDTO.getFirstName(), emp.getFirstName());
		assertEquals(empDTO.getLastName(), emp.getLastName());

		assertTrue(empDTO.getAge() == 26);
	}

	@Test
	void createEmployee_ThrowException() {
		EmployeeDTO empDTO = new EmployeeDTO();
		empDTO.setFirstName("Rahul");
		empDTO.setLastName("R");
		empDTO.setAge(26);

		Mockito.when(employeeRepository.save(Mockito.any(Employee.class)))
				.thenThrow(new RuntimeException("Database error"));

		assertThrows(RuntimeException.class, () -> {
			employeeService.createEmployee(empDTO);
		});
	}

	@Test
	void getEmployeeById_returnEmployeeDTO() {
		int id = 1;

		Employee emp = new Employee();
		emp.setEmployeeId(id);
		emp.setFirstName("Rahul");
		emp.setLastName("R");
		emp.setAge(26);
		emp.setDepartment_id(id);

		DepartmentDTO dept = new DepartmentDTO();
		dept.setDepartment_name("Engineering");
		dept.setDepartment_head("Justin");

		Mockito.when(employeeRepository.findById(id)).thenReturn(Optional.of(emp));
		Mockito.when(departmentInterface.getDepartmentById(id)).thenReturn(dept);

		EmployeeDTO result = employeeService.getEmployeeById(id);

		assertEquals("Rahul", result.getFirstName());
		assertEquals("Engineering", result.getDepartmentName());
	}

	@Test
	void getEmployeeById_shouldThrowException() {
		int id = 100;

		Mockito.when(employeeRepository.findById(id)).thenReturn(Optional.empty());

		assertThrows(EmployeeNotFoundException.class, () -> {
			employeeService.getEmployeeById(id);
		});
	}

	@Test
	void getEmployeeById_ThrowException() {
		int id = 1;

		Employee emp = new Employee();
		emp.setEmployeeId(id);
		emp.setFirstName("Rahul");
		emp.setLastName("R");
		emp.setAge(26);
		emp.setDepartment_id(id);

		Mockito.when(employeeRepository.findById(id)).thenReturn(Optional.of(emp));
		Mockito.when(departmentInterface.getDepartmentById(id))
				.thenThrow(new RuntimeException("Department service unavailable"));

		assertThrows(RuntimeException.class, () -> {
			employeeService.getEmployeeById(id);
		});
	}

	@Test
	void getAllEmployee_whenEmployeesExist() {
		List<Employee> employeeList = new ArrayList<>();
		Employee emp1 = new Employee();
		emp1.setFirstName("Rahul");
		emp1.setLastName("R");
		emp1.setAge(26);
		employeeList.add(emp1);

		Mockito.when(employeeRepository.findAll()).thenReturn(employeeList);

		List<EmployeeDTO> result = employeeService.getAllEmployee();

		assertFalse(result.isEmpty());
		assertEquals("Rahul", result.get(0).getFirstName());
	}

	@Test
	void getAllEmployee_shouldThrowException() {
		Mockito.when(employeeRepository.findAll()).thenReturn(Collections.emptyList());

		assertThrows(EmployeeNotFoundException.class, () -> {
			employeeService.getAllEmployee();
		});
	}

	@Test
	void updateEmployee_shouldReturnUpdatedMessage() {
		int id = 1;

		EmployeeDTO dto = new EmployeeDTO();
		dto.setFirstName("Rahul");
		dto.setLastName("R");
		dto.setAge(26);

		Employee existingEmp = new Employee();
		existingEmp.setEmployeeId(id);
		existingEmp.setFirstName("OldName");

		Mockito.when(employeeRepository.findById(id)).thenReturn(Optional.of(existingEmp));
		Mockito.when(employeeRepository.save(Mockito.any(Employee.class))).thenReturn(existingEmp);

		String result = employeeService.updateEmployee(dto, id);

		assertEquals("Employee updated", result);
	}

	@Test
	void updateEmployee_shouldReturnCreatedMessage() {
		int id = 2;

		EmployeeDTO dto = new EmployeeDTO();
		dto.setEmployeeId(2);
		dto.setFirstName("New");
		dto.setLastName("Employee");
		dto.setAge(30);

		Mockito.when(employeeRepository.findById(id)).thenReturn(Optional.empty());
		Mockito.when(employeeRepository.save(Mockito.any(Employee.class))).thenReturn(new Employee());

		String result = employeeService.updateEmployee(dto, id);

		assertEquals("New employee created with id: 2", result);
	}

	@Test
	void deleteEmployee_shouldReturnSuccessMessage() {
		int id = 1;

		Employee emp = new Employee();
		emp.setEmployeeId(id);
		emp.setFirstName("Rahul");

		Mockito.when(employeeRepository.findById(id)).thenReturn(Optional.of(emp));
		// Mockito.when(employeeRepository.deleteById(id));
		// Mockito.doNothing().when(employeeRepository).deleteById(id);
		// Mockito.doNothing().doThrow(new
		// RuntimeException()).when(employeeRepository).deleteById(id);

		String result = employeeService.deleteEmployee(id);

		assertEquals("Employee id: " + id + " Deleted Successfully", result);

		Mockito.verify(employeeRepository).deleteById(id);

	}

	@Test
	void deleteEmployee_shouldThrowException() {
		int id = 99;

		Mockito.when(employeeRepository.findById(id)).thenReturn(Optional.empty());

		assertThrows(EmployeeNotFoundException.class, () -> {
			employeeService.deleteEmployee(id);
		});
	}

	@Test
	void getEmployeesByDepartment_shouldReturnFilteredEmployeesWithDeptDetails() {
		int departmentId = 101;

		Employee emp1 = new Employee();
		emp1.setEmployeeId(1);
		emp1.setFirstName("Rahul");
		emp1.setLastName("R");
		emp1.setAge(26);
		emp1.setDepartment_id(departmentId);

		Employee emp2 = new Employee();
		emp2.setEmployeeId(2);
		emp2.setFirstName("Priya");
		emp2.setLastName("S");
		emp2.setAge(28);
		emp2.setDepartment_id(102);

		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(emp1);
		employeeList.add(emp2);

		DepartmentDTO deptDTO = new DepartmentDTO();
		deptDTO.setDepartment_name("Engineering");
		deptDTO.setDepartment_head("Harish");
		deptDTO.setContact_email("engg@company.com");
		deptDTO.setContact_number("1234567890");

		Mockito.when(employeeRepository.findAll()).thenReturn(employeeList);
		Mockito.when(departmentInterface.getDepartmentById(departmentId)).thenReturn(deptDTO);

		List<EmployeeDTO> result = employeeService.getEmployeesByDepartment(departmentId);

		assertEquals(1, result.size());
		EmployeeDTO dto = result.get(0);
		assertEquals("Rahul", dto.getFirstName());
		assertEquals("Engineering", dto.getDepartmentName());
		assertEquals("Harish", dto.getDepartmentHead());
		assertEquals("engg@company.com", dto.getDeptContactEmail());
		assertEquals("1234567890", dto.getDeptContactNum());
	}

	@Test
	void getEmployeesByDepartment_shouldThrowException() {
		Mockito.when(employeeRepository.findAll()).thenReturn(Collections.emptyList());

		assertThrows(EmployeeNotFoundException.class, () -> {
			employeeService.getEmployeesByDepartment(101);
		});
	}

	@Test
	void getAllDepartment_shouldReturnDepartmentList() {
		DepartmentDTO dept1 = new DepartmentDTO();
		dept1.setDepartment_name("Engineering");
		dept1.setDepartment_head("Harish");
		dept1.setContact_email("engg@company.com");
		dept1.setContact_number("1234567890");

		DepartmentDTO dept2 = new DepartmentDTO();
		dept2.setDepartment_name("HR");
		dept2.setDepartment_head("Priya");
		dept2.setContact_email("hr@company.com");
		dept2.setContact_number("9876543210");

		List<DepartmentDTO> mockDeptList = new ArrayList<>();
		mockDeptList.add(dept1);
		mockDeptList.add(dept2);

		Mockito.when(departmentInterface.getAllDepartment()).thenReturn(mockDeptList);

		List<DepartmentDTO> result = employeeService.getAllDepartment();

		assertEquals(2, result.size());
		assertEquals("Engineering", result.get(0).getDepartment_name());
		assertEquals("HR", result.get(1).getDepartment_name());
	}

	@Test
	void getAllDepartment_shouldReturnEmptyList() {
		Mockito.when(departmentInterface.getAllDepartment()).thenReturn(Collections.emptyList());

		List<DepartmentDTO> result = employeeService.getAllDepartment();

		assertTrue(result.isEmpty());
	}
}
