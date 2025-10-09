package com.first.project.own_project.Service;

import java.util.List;

import com.first.project.own_project.DTO.DepartmentDTO;
import com.first.project.own_project.DTO.EmployeeDTO;

public interface EmployeeService {
	
	public List<EmployeeDTO> getAllEmployee();
	
	public EmployeeDTO getEmployeeById(int id);
	
	public String createEmployee(EmployeeDTO employeeDTO);
	
	public String updateEmployee(EmployeeDTO employeeDTO, int id);
	
	public String deleteEmployee(int id);

	public List<EmployeeDTO> getEmployeesByDepartment(int departmentId);

	public List<DepartmentDTO> getAllDepartment();
}
