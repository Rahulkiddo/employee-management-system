package com.first.project.own_project.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.first.project.own_project.DTO.DepartmentDTO;
import com.first.project.own_project.DTO.EmployeeDTO;
import com.first.project.own_project.Exception.EmployeeNotFoundException;
import com.first.project.own_project.Feign.DepartmentInterface;
import com.first.project.own_project.Mapper.Mapper;
import com.first.project.own_project.Model.Employee;
import com.first.project.own_project.Repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);


	@Autowired
	EmployeeRepository employeeRepository;
	
	@Autowired
	DepartmentInterface departmentInterface;

	public List<EmployeeDTO> getAllEmployee() {

		List<Employee> employees = employeeRepository.findAll();

		logger.info("Employee Size "+employees.size());
		
		if (employees.isEmpty()) {
			throw new EmployeeNotFoundException("No employees found");
		}

		List<EmployeeDTO> dtoList = new ArrayList<>();
		for (Employee emp : employees) {
			EmployeeDTO dto = Mapper.toDTO(emp);
			dtoList.add(dto);
		}

		return dtoList;
	}

	public EmployeeDTO getEmployeeById(int id) {
	//	Optional<Employee> employee = employeeRepository.findById(id);
		
		Employee employee = employeeRepository.findById(id)
			    .orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " not found"));

		int dpt_id = employee.getDepartment_id();
		
		DepartmentDTO dept = departmentInterface.getDepartmentById(dpt_id);

		EmployeeDTO dto = Mapper.toDTO(employee);
		
		dto.setDepartmentName(dept.getDepartment_name());
		dto.setDepartmentHead(dept.getDepartment_head());
		dto.setDeptContactEmail(dept.getContact_email());
		dto.setDeptContactNum(dept.getContact_number());

		
		return dto;
	}

	public String createEmployee(EmployeeDTO employeeDTO) {

	    Employee employee = Mapper.toEntity(employeeDTO);

		employeeRepository.save(employee);
		return "New Employee Created";
	}

	public String updateEmployee(EmployeeDTO employeeDTO, int id) {

		Optional<Employee> existingEmp = employeeRepository.findById(id);

		Employee employee = Mapper.toEntity(employeeDTO);
		employee.setEmployeeId(id); 

		employeeRepository.save(employee); 
		
		if (existingEmp.isPresent()) {
			return "Employee updated";
		} else {
			return "New employee created with id: "+id;
		}
	}
	
	public String deleteEmployee(int id) {
		Employee extEmp = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

		if (id == extEmp.getEmployeeId()) {
			employeeRepository.deleteById(id);
			return "Employee id: " + id + " Deleted Successfully";
		} else {
			return null;
		}
	}

	@Override
	public List<EmployeeDTO> getEmployeesByDepartment(int departmentId) {
		
		List<Employee> employees = employeeRepository.findAll();
		
		logger.info("Dept ", employees.size());
		
		if (employees.isEmpty()) {
			throw new EmployeeNotFoundException("No employees found");
		}

		DepartmentDTO deptList = departmentInterface.getDepartmentById(departmentId);
		
		logger.info("Dept ", deptList.getDepartment_name());

		List<EmployeeDTO> dtoList = new ArrayList<>();
		for (Employee emp : employees) {
			EmployeeDTO dto = Mapper.toDTO(emp);
			dtoList.add(dto);
		}
		
		List<EmployeeDTO> empDept = new ArrayList<>();
		for(EmployeeDTO emp : dtoList) {
			if(emp.getDepartmentID() == departmentId) {
				emp.setDepartmentName(deptList.getDepartment_name());
				emp.setDepartmentHead(deptList.getDepartment_head());
				emp.setDeptContactEmail(deptList.getContact_email());
				emp.setDeptContactNum(deptList.getContact_number());
				empDept.add(emp);
			}
		}
		return empDept;
	}

	@Override
	public List<DepartmentDTO> getAllDepartment() {
		return departmentInterface.getAllDepartment();
	}

}

	
	

