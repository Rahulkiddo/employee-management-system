package com.first.project.own_project.Mapper;

import com.first.project.own_project.DTO.EmployeeDTO;
import com.first.project.own_project.Model.Employee;

public class Mapper {

	public static EmployeeDTO toDTO(Employee employee) {
		if (employee == null)
			return null;

		EmployeeDTO dto = new EmployeeDTO();

		dto.setEmployeeId(employee.getEmployeeId());
		dto.setAge(employee.getAge());
		dto.setFirstName(employee.getFirstName());
		dto.setLastName(employee.getLastName());
		dto.setMobileNo(employee.getMobileNo());
		dto.setGenderIdentity(employee.getGender());
		dto.setLocation(employee.getLocation());
		dto.setAddress(employee.getAddress());
		dto.setState(employee.getState());
		dto.setCountry(employee.getCountry());
		dto.setDesignation(employee.getDesignation());
		dto.setDob(employee.getDob());
		dto.setDoj(employee.getDoj());
		dto.setEmailId(employee.getEmailId());
		
		dto.setBonus(employee.getBonus());
		dto.setIncentive(employee.getIncentive());
		dto.setHike(employee.getHike());
		dto.setGrossSalary(employee.getGrossSalary());
		dto.setBasicSalary(employee.getBasicSalary());
		
	//	dto.setDepartment(employee.getDepartment());
		dto.setDepartmentID(employee.getDepartment_id());


		return dto;
	}

	public static Employee toEntity(EmployeeDTO dto) {
		if (dto == null)
			return null;

		// Department department = new Department();

		Employee employee = new Employee();

		employee.setEmployeeId(dto.getEmployeeId());
		employee.setAge(dto.getAge());
		employee.setFirstName(dto.getFirstName());
		employee.setLastName(dto.getLastName());
		employee.setMobileNo(dto.getMobileNo());
		employee.setGender(dto.getGenderIdentity());
		employee.setLocation(dto.getLocation());
		employee.setAddress(dto.getAddress());
		employee.setState(dto.getState());
		employee.setCountry(dto.getCountry());
		employee.setDesignation(dto.getDesignation());
		employee.setDob(dto.getDob());
		employee.setDoj(dto.getDoj());
		employee.setEmailId(dto.getEmailId());
		
		employee.setBonus(dto.getBonus());
		employee.setIncentive(dto.getIncentive());
		employee.setHike(dto.getHike());
		employee.setGrossSalary(dto.getGrossSalary());
		employee.setBasicSalary(dto.getBasicSalary());


		
//		employee.setDepartment(dto.getDepartment());
		employee.setDepartment_id(dto.getDepartmentID());

		return employee;
	}
}

